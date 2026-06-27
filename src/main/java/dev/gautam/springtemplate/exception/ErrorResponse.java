package dev.gautam.springtemplate.exception;

import java.time.Instant;

public record ErrorResponse(String message, Instant timestamp, int status) {}
