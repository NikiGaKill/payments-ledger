package io.github.nikigakill.ledger;

public enum Currency {
    USD(2),
    JPY(0);

    private final int scale;

    Currency(int scale) {
        this.scale = scale;
    }

    public int scale() {
        return scale;
    }
}
