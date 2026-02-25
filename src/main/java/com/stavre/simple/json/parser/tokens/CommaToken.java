package com.stavre.simple.json.parser.tokens;

import lombok.EqualsAndHashCode;
import lombok.ToString;

@ToString
@EqualsAndHashCode
public class CommaToken implements Token {
    @Override
    public TokenType getTokenType() {
        return TokenType.COMMA;
    }

    @Override
    public String getValue() {
        return ",";
    }

    @Override
    public boolean isValid() {
        return true;
    }
}
