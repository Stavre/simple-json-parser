package com.stavre.simple.json.parser.tokens;

import lombok.EqualsAndHashCode;
import lombok.ToString;
import java.util.regex.Pattern;

@ToString
@EqualsAndHashCode
public class NumberToken implements Token {
    private final String value;
    private static final Pattern INTEGER_PART_REGEX = Pattern.compile("^-?(0|[1-9](?:[0-9]*))$");
    private static final Pattern FRACTION_PART_REGEX = Pattern.compile("^(\\.\\d+)$");
    private static final Pattern EXPONENT_PART_REGEX = Pattern.compile("[eE][+-]?\\d+\n");

    public NumberToken(String value) {
        this.value = value;
    }

    @Override
    public TokenType getTokenType() {
        return TokenType.NUMBER;
    }

    @Override
    public String getValue() {
        return value;
    }

    private static boolean matchesPartRegex(String part, Pattern regex) {
        return regex.matcher(part).find();
    }

    private String getFirstPart() {
        int pointPosition = value.indexOf(".");
        if (pointPosition == -1) {
            return value;
        }

        return value.substring(0, pointPosition);
    }

    private String getFractionalPart() {
        int pointPosition = value.indexOf(".");
        if (pointPosition == -1) {
            return null;
        }

        int exponentSymbolPosition = Math.max(value.indexOf("e"), value.indexOf("E"));

        if (exponentSymbolPosition == -1) {
            return value.substring(pointPosition);
        }

        return value.substring(pointPosition, exponentSymbolPosition);
    }

    private String getExponentPart() {
        int exponentSymbolPosition = Math.min(value.indexOf("e"), value.indexOf("E"));

        if (exponentSymbolPosition == -1) {
            return null;
        }

        return value.substring(exponentSymbolPosition);
    }

    private boolean isFirstPartValid() {
        String firstPart = getFirstPart();

        return matchesPartRegex(firstPart, INTEGER_PART_REGEX);
    }

    private boolean isFractionPartValid() {
        String fractionPart = getFractionalPart();

        if (fractionPart == null) {
            return true;
        }

        if (fractionPart.isEmpty()) {
            return false;
        }

        return matchesPartRegex(fractionPart, FRACTION_PART_REGEX);
    }

    private boolean isExponentPartValid() {
        String exponentPart = getExponentPart();

        if (exponentPart == null) {
            return true;
        }

        if (exponentPart.isEmpty()) {
            return false;
        }

        return matchesPartRegex(exponentPart, EXPONENT_PART_REGEX);
    }

    @Override
    public boolean isValid() {
        if (value.isBlank()) {
            return false;
        }

        boolean validIntegerPart = isFirstPartValid();
        boolean validFractionPart = isFractionPartValid();
        boolean validExponentPart = isExponentPartValid();

        return validIntegerPart && validFractionPart && validExponentPart;
    }
}