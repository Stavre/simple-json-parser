package com.stavre.simple.json.parser.tokens;

import lombok.EqualsAndHashCode;
import lombok.ToString;

@ToString
@EqualsAndHashCode
public class ColonToken implements Token {
    @Override
    public TokenType getTokenType() {
        return TokenType.COLON;
    }

    @Override
    public String getValue() {
        return ":";
    }

    @Override
    public boolean isValid() {
        return true;
    }
}
