package com.stavre.simple.json.parser.nodes;

import java.math.BigDecimal;
import java.util.Optional;

public interface Node {

    NodeType getType();

    default boolean isKeyPresent(String xpath) {
        throw new ClassCastException("Node type %s does not support this method".formatted(getType()));
    }

    Optional<Node> get(String key);

    Optional<Node> get(int index);

    default boolean isNull() {
        return false;
    }

    default boolean isValuePresent() {
        return true;
    }

    default Optional<BigDecimal> asNumber() {
        throw new ClassCastException("Node type is %s, not NUMBER".formatted(getType()));
    }

    default Optional<String> asString() {
        throw new ClassCastException("Node type is %s, not STRING".formatted(getType()));
    }

    default Optional<ListNode> asList() {
        throw new ClassCastException("Node type is %s, not LIST".formatted(getType()));
    }

    default Optional<Boolean> asBoolean() {
        throw new ClassCastException("Node type is %s, not BOOLEAN".formatted(getType()));
    }

    default Optional<ObjectNode> asObject() {
        throw new ClassCastException("Node type is %s, not BOOLEAN".formatted(getType()));
    }
}
