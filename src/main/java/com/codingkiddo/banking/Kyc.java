package com.codingkiddo.banking;

import java.time.Instant;

public record Kyc(String type, boolean primary, Instant uploadedAt) {}
