package com.stavre.simple.json.parser.nodes;

import lombok.EqualsAndHashCode;
import lombok.ToString;
import com.stavre.simple.json.parser.tokens.BooleanToken;
import java.util.Optional;

@ToString
@EqualsAndHashCode
public class BooleanNode implements Node {
    BooleanToken token;

    public BooleanNode(BooleanToken token) {
        this.token = token;
    }

    @Override
    public NodeType getType() {
        return NodeType.BOOLEAN;
    }

    @Override
    public Optional<Node> get(String key) {
        throw new ClassCastException("BOOLEAN does not support get method");
    }

    @Override
    public Optional<Node> get(int index) {
        throw new ClassCastException("BOOLEAN does not support get method");
    }

    @Override
    public Optional<Boolean> asBoolean() {
        return Optional.of(Boolean.valueOf(token.getValue()));
    }
}
