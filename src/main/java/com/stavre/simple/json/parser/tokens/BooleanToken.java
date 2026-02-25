package com.stavre.simple.json.parser.tokens;

import lombok.EqualsAndHashCode;
import lombok.ToString;
import java.util.Objects;

@ToString
@EqualsAndHashCode
public class BooleanToken implements Token {

    private final String value;

    public BooleanToken(String value) {
        this.value = value;
    }

    @Override
    public TokenType getTokenType() {
        return TokenType.BOOLEAN;
    }

    @Override
    public String getValue() {
        return value;
    }

    @Override
    public boolean isValid() {
        if (Objects.equals(value, "true")) {
            return true;
        }

        return Objects.equals(value, "false");
    }
}
