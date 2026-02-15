package com.jordychila;

public enum Size {

    SMALL(200),
    MEDIUM(300),
    LARGE(400);

    private final int ml;

    Size(int ml) {
        this.ml = ml;
    }

    public int getMl() {
        return ml;
    }
}
