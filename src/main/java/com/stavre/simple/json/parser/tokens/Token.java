package com.stavre.simple.json.parser.tokens;

public interface Token {
    TokenType getTokenType();

    String getValue();

    boolean isValid();
}
