package com.codingkiddo.banking;

import java.math.BigDecimal;

public class TxnLine {
    private final String gl;
    private final BigDecimal amount;

    public TxnLine(String gl, BigDecimal amount) {
        this.gl = gl;
        this.amount = amount;
    }

    public String gl() {
        return gl;
    }

    public BigDecimal amount() {
        return amount;
    }

    @Override
    public String toString() {
        return gl + ":" + amount;
    }
}
