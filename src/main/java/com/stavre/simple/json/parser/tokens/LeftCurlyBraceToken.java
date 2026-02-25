package com.stavre.simple.json.parser.tokens;

import lombok.EqualsAndHashCode;
import lombok.ToString;

@ToString
@EqualsAndHashCode
public class LeftCurlyBraceToken implements Token {
    @Override
    public TokenType getTokenType() {
        return TokenType.LEFT_CURLY_BRACE;
    }

    @Override
    public String getValue() {
        return "{";
    }

    @Override
    public boolean isValid() {
        return true;
    }
}
