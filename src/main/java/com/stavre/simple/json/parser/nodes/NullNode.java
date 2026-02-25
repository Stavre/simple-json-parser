package com.stavre.simple.json.parser.nodes;

import lombok.EqualsAndHashCode;
import lombok.ToString;
import java.util.Optional;

@ToString
@EqualsAndHashCode
public class NullNode implements Node {

    @Override
    public NodeType getType() {
        return NodeType.NULL;
    }

    @Override
    public Optional<Node> get(String key) {
        throw new ClassCastException("NULL does not support get method");
    }

    @Override
    public Optional<Node> get(int index) {
        throw new ClassCastException("NULL does not support get method");
    }

    @Override
    public boolean isNull() {
        return true;
    }

    @Override
    public boolean isValuePresent() {
        return false;
    }
}
