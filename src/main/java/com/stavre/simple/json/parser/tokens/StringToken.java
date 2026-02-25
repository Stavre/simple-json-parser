package com.stavre.simple.json.parser.tokens;

import lombok.EqualsAndHashCode;
import lombok.ToString;

@ToString
@EqualsAndHashCode
public class StringToken implements Token {

    private final String value;

    public StringToken(String value) {
        this.value = value;
    }

    @Override
    public TokenType getTokenType() {
        return TokenType.STRING;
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
