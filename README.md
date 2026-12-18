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
