# payments-ledger

![CI](https://github.com/NikiGaKill/payments-ledger/actions/workflows/ci.yml/badge.svg)

A small payments backend: accounts, money transfers between them, and a double-entry ledger.
Built with plain Java 21 (no Spring), focusing on money correctness: no overdrafts under concurrent load,
idempotent transfers and reliable event publishing.

> Work in progress.

## Run locally

```bash
docker compose up -d   # PostgreSQL
mvn test               # tests
```

## Design decisions

### Money

**Value object as a record.**
Money is a value object: it has no identity and is defined only by its amount and currency. Two `Money` objects with the same amount and currency are interchangeable. As a record, it is immutable and gets value-based `equals` and `hashCode` for free. Operations like `add` return a new `Money` instead of changing the existing one.

**Scale comes from the currency.**
Each currency has its own number of decimal places (minor units): USD has 2, JPY has 0. The scale is stored in the `Currency` enum, and `Money` normalizes every amount to it.

**No silent rounding.**
`Money` never rounds silently. An amount with more decimal places than the currency allows (for example, 10.005 USD) is rejected with an exception, because silent rounding hides errors and can create or lose cents.

**10.0 USD equals 10.00 USD.**
`BigDecimal.equals` compares both the value and the scale, so 10.0 and 10.00 are not equal. `Money` normalizes the amount to the currency's scale in its constructor, so both become 10.00, and the default record `equals` works correctly.

**Amounts can be negative.**
Amounts can be negative: ledger entries need signed values (-100 for the sender, +100 for the receiver), and so do intermediate calculations like `balance - amount`. Business rules such as "a transfer amount is positive" or "a balance never goes below zero" belong to the domain (`Transfer`, `Account`), not to `Money`. An alternative is an always-positive amount plus a DEBIT/CREDIT direction. It is closer to accounting language, but adds code without benefit at this scale.
