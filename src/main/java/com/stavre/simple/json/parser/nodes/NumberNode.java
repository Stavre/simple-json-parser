package com.stavre.simple.json.parser.nodes;

import lombok.EqualsAndHashCode;
import lombok.ToString;
import com.stavre.simple.json.parser.tokens.NumberToken;
import java.math.BigDecimal;
import java.util.Optional;

@ToString
@EqualsAndHashCode
public class NumberNode implements Node {
    NumberToken token;

    public NumberNode(NumberToken token) {
        this.token = token;
    }

    @Override
    public NodeType getType() {
        return NodeType.NUMBER;
    }

    @Override
    public Optional<Node> get(String key) {
        throw new ClassCastException("NUMBER does not support get method");
    }

    @Override
    public Optional<Node> get(int index) {
        throw new ClassCastException("NUMBER does not support get method");
    }

    @Override
    public Optional<BigDecimal> asNumber() {
        return Optional.of(new BigDecimal(token.getValue()));
    }
}
