package com.stavre.simple.json.parser.nodes;

import lombok.EqualsAndHashCode;
import lombok.ToString;
import com.stavre.simple.json.parser.tokens.StringToken;
import java.util.Optional;

@ToString
@EqualsAndHashCode
public class StringNode implements Node {
    StringToken token;

    public StringNode(StringToken token) {
        this.token = token;
    }

    @Override
    public NodeType getType() {
        return NodeType.STRING;
    }

    @Override
    public Optional<Node> get(String key) {
        throw new ClassCastException("STRING does not support get method");
    }

    @Override
    public Optional<Node> get(int index) {
        throw new ClassCastException("STRING does not support get method");
    }

    @Override
    public Optional<String> asString() {
        return Optional.of(token.getValue());
    }
}
