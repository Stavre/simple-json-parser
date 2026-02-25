package com.stavre.simple.json.parser.tokens;

import lombok.EqualsAndHashCode;
import lombok.ToString;

@ToString
@EqualsAndHashCode
public class LeftSquareBracketToken implements Token {
    @Override
    public TokenType getTokenType() {
        return TokenType.LEFT_SQUARE_BRACKET;
    }

    @Override
    public String getValue() {
        return "[";
    }

    @Override
    public boolean isValid() {
        return true;
    }
}
