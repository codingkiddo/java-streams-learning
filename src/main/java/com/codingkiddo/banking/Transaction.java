package com.codingkiddo.banking;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class Transaction {
    private final String id;
    private final Instant ts;
    private final List<TxnLine> lines = new ArrayList<>();
    private final String counterparty;

    public Transaction(String id, Instant ts, String counterparty) {
        this.id = id;
        this.ts = ts;
        this.counterparty = counterparty;
    }

    public String id() {
        return id;
    }

    public Instant ts() {
        return ts;
    }

    public String counterparty() {
        return counterparty;
    }

    public List<TxnLine> lines() {
        return lines;
    }

    @Override
    public String toString() {
        return "Txn(" + id + ")";
    }
}
