package com.stavre.simple.json.parser.tokens;

import lombok.EqualsAndHashCode;
import lombok.ToString;

@ToString
@EqualsAndHashCode
public class SpaceToken implements Token {
    private static final String value = " ";

    @Override
    public TokenType getTokenType() {
        return TokenType.SPACE;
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
