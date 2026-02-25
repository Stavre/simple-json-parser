package com.stavre.simple.json.parser;

import static com.stavre.simple.json.parser.tokens.TokenType.STRING;
import static com.stavre.simple.json.parser.tokens.TokenType.NULL;
import static com.stavre.simple.json.parser.tokens.TokenType.NUMBER;
import static com.stavre.simple.json.parser.tokens.TokenType.BOOLEAN;

import com.stavre.simple.json.parser.nodes.Node;
import com.stavre.simple.json.parser.nodes.ListNode;
import com.stavre.simple.json.parser.nodes.ObjectNode;
import com.stavre.simple.json.parser.nodes.NumberNode;
import com.stavre.simple.json.parser.nodes.StringNode;
import com.stavre.simple.json.parser.nodes.NullNode;
import com.stavre.simple.json.parser.nodes.BooleanNode;
import com.stavre.simple.json.parser.tokens.Token;
import com.stavre.simple.json.parser.tokens.TokenType;
import com.stavre.simple.json.parser.tokens.NumberToken;
import com.stavre.simple.json.parser.tokens.StringToken;
import com.stavre.simple.json.parser.tokens.BooleanToken;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Parser {
    private static int INDEX = 0;
    private static Token CURRENT_TOKEN;
    private static int SIZE;

    public static Node parse(List<Token> tokenList) {
        List<Token> tokens = tokenList.stream()
                .filter(token -> !token.getTokenType().equals(TokenType.SPACE))
                .toList();
        SIZE = tokens.size();
        INDEX = 0;

        if (tokens.isEmpty()) {
            throw new IllegalArgumentException("Input is an empty list");
        }

        if (tokens.getFirst().getTokenType().equals(TokenType.LEFT_CURLY_BRACE)) {
            return processObject(tokens);
        } else if (tokens.getFirst().getTokenType().equals(TokenType.LEFT_SQUARE_BRACKET)) {
            return processList(tokens);
        } else {
            throw new IllegalArgumentException("Token %s cannot be the first token".formatted(tokens.getFirst()));
        }
    }

    private static ObjectNode processObject(List<Token> tokens) {
        Map<String, Node> values = new HashMap<>();
        INDEX++;
        boolean isKey = false;
        String key = null;
        Node value;
        Token token = tokens.get(INDEX);

        while (INDEX < tokens.size() && !token.getTokenType().equals(TokenType.RIGHT_CURLY_BRACE)) {
            if (List.of(STRING, NULL, NUMBER, BOOLEAN).contains(token.getTokenType())) {
                if (isKey) {
                    value = switch (token.getTokenType()) {
                        case NUMBER -> new NumberNode((NumberToken) token);
                        case STRING -> new StringNode((StringToken) token);
                        case BOOLEAN -> new BooleanNode((BooleanToken) token);
                        case NULL -> new NullNode();
                        default ->
                                throw new IllegalArgumentException(
                                        "token type %s cannot be a value of ObjectNode"
                                        .formatted(token.getTokenType())
                                );
                    };
                    values.put(key, value);
                    isKey = false;
                } else if (token.getTokenType().equals(STRING)) {
                    key = token.getValue();
                    isKey = true;
                }
            }

            if (token.getTokenType().equals(TokenType.LEFT_CURLY_BRACE)) {
                value = processObject(tokens);
                values.put(key, value);
                isKey = false;
            }
            if (token.getTokenType().equals(TokenType.LEFT_SQUARE_BRACKET)) {
                value = processList(tokens);
                values.put(key, value);
                isKey = false;
            }

            INDEX++;
            token = tokens.get(INDEX);
        }

        return new ObjectNode(values);
    }

    private static ListNode processList(List<Token> tokens) {
        List<Node> values = new ArrayList<>();
        INDEX++;
        CURRENT_TOKEN = tokens.get(INDEX);

        while (INDEX < SIZE && !CURRENT_TOKEN.getTokenType().equals(TokenType.RIGHT_SQUARE_BRACKET)) {
            switch (CURRENT_TOKEN.getTokenType()) {
                case LEFT_CURLY_BRACE -> values.add(processObject(tokens));
                case LEFT_SQUARE_BRACKET -> values.add(processList(tokens));
                case COMMA, COLON -> {
                    break;
                }
                default -> values.add(getTokenInstance(CURRENT_TOKEN));
            }
            INDEX++;
            CURRENT_TOKEN = tokens.get(INDEX);
        }
        return new ListNode(values);
    }

    private static Node getTokenInstance(Token token) {
        return switch (token.getTokenType()) {
            case NUMBER -> new NumberNode((NumberToken) token);
            case STRING -> new StringNode((StringToken) token);
            case BOOLEAN -> new BooleanNode((BooleanToken) token);
            case NULL -> new NullNode();
            default ->
                    throw new ClassCastException(
                            "Token of type %s cannot be converted into a node"
                            .formatted(token.getTokenType())
                    );
        };
    }
}
