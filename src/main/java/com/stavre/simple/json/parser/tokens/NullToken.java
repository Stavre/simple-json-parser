package com.stavre.simple.json.parser.tokens;

import lombok.EqualsAndHashCode;
import lombok.ToString;

@ToString
@EqualsAndHashCode
public class NullToken implements Token {
    private static final String value = "null";

    @Override
    public TokenType getTokenType() {
        return TokenType.NULL;
    }

    @Override
    public String getValue() {
        return value;
    }

    @Override
    public boolean isValid() {
        return true;
    }
}
