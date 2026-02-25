package com.stavre.simple.json.parser.tokens;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class Tokenizer {

    private static int INDEX;
    private static int SIZE;

    public static List<Token> tokenize(String json) {
        SIZE = json.length();
        INDEX = -1;
        List<Token> tokens = new ArrayList<>();

        while (INDEX < SIZE - 1) {
            INDEX++;
            char currentChar = json.charAt(INDEX);
            switch (currentChar) {
                case '[':
                    {
                        tokens.add(new LeftSquareBracketToken());
                        break;
                    }
                case ']':
                    {
                        tokens.add(new RightSquareBracketToken());
                        break;
                    }
                case '{':
                    {
                        tokens.add(new LeftCurlyBraceToken());
                        break;
                    }
                case '}':
                    {
                        tokens.add(new RightCurlyBraceToken());
                        break;
                    }
                case ':':
                    {
                        tokens.add(new ColonToken());
                        break;
                    }
                case ',':
                    {
                        tokens.add(new CommaToken());
                        break;
                    }
                case '"':
                    {
                        tokens.add(getStringToken(json));
                        break;
                    }
                case '\n', ' ', '\t', '\r':
                    {
                        tokens.add(new SpaceToken());
                        break;
                    }
                default:
                    tokens.add(getToken(json));
            }
        }

        if (!matchingBracesAndBrackets(tokens)) {
            throw new IllegalArgumentException("Number of Braces/Brackets does not match");
        }

        Optional<Token> invalidToken = tokens.stream().filter(token -> !token.isValid()).findAny();
        if (invalidToken.isPresent()) {
            throw new IllegalArgumentException("Invalid token");
        }
        return tokens;
    }

    private static Token getToken(String json) {
        int nextCommaPosition = json.indexOf(',', INDEX);
        int nextRightCurlyBracePosition = json.indexOf('}', INDEX);
        int nextRightSquareBracketPosition = json.indexOf(']', INDEX);
        int nextColonPosition = json.indexOf(':', INDEX);
        int nextSpacePosition = json.indexOf(' ', INDEX);
        int nextNewLinePosition = json.indexOf('\n', INDEX);
        int nextTabPosition = json.indexOf('\t', INDEX);
        int nextReturnPosition = json.indexOf('\r', INDEX);

        Integer endIndex = Stream.of(nextColonPosition,
                        nextCommaPosition,
                        nextRightCurlyBracePosition,
                        nextRightSquareBracketPosition,
                        nextReturnPosition,
                        nextSpacePosition,
                        nextNewLinePosition,
                        nextTabPosition).filter(pos -> pos != -1)
                .min(Comparator.naturalOrder())
                .orElseThrow(() -> new IllegalArgumentException(
                        "No token could be created for %s."
                                .formatted(json.substring(INDEX, INDEX + 15)))
                );

        String value = json.substring(INDEX, endIndex);
        INDEX = endIndex - 1;

        boolean isBooleanToken = List.of("false", "true").contains(value);
        boolean isNullToken = "null".equals(value);

        if (isBooleanToken) {
            return new BooleanToken(value);
        } else if (isNullToken) {
            return new NullToken();
        } else {
            return new NumberToken(value);
        }
    }

    private static Token getStringToken(String json) {
        int startPosition = INDEX;
        while (INDEX < SIZE) {
            INDEX++;
            boolean endCharacterEncountered = json.charAt(INDEX) == '"';

            if (!endCharacterEncountered) {
                continue;
            }

            boolean endCharacterEscaped = json.charAt(INDEX - 1) == '\\';

            if (!endCharacterEscaped) {
                break;
            }
        }

        return new StringToken(json.substring(startPosition + 1, INDEX));
    }

    private static boolean matchingBracesAndBrackets(List<Token> tokens) {
        long leftBraces = tokens.stream().filter(token -> token instanceof LeftCurlyBraceToken).count();
        long rightBraces = tokens.stream().filter(token -> token instanceof RightCurlyBraceToken).count();

        long leftBrackets = tokens.stream().filter(token -> token instanceof LeftSquareBracketToken).count();
        long rightBrackets = tokens.stream().filter(token -> token instanceof RightSquareBracketToken).count();

        return (leftBraces == rightBraces) && (leftBrackets == rightBrackets);
    }
}
