package com.stavre.simple.json.parser.nodes;

import lombok.EqualsAndHashCode;
import lombok.ToString;
import java.util.List;
import java.util.Optional;

@ToString
@EqualsAndHashCode
public class ListNode implements Node {
    List<Node> values;

    public ListNode(List<Node> values) {
        this.values = values;
    }

    private static boolean hasIndex(int index, List<Node> value) {
        return index >= 0 && index < value.size();
    }

    private static boolean isLastKey(String xpath) {
        return xpath.indexOf('/') == -1;
    }

    private static String getNextXpath(String xpath) {
        if (isLastKey(xpath)) {
            return "";
        }

        return xpath.substring(xpath.indexOf('/') + 1);
    }

    @Override
    public boolean isKeyPresent(String xpath) {
        int index = getKey(xpath);
        boolean isLastKey = isLastKey(xpath);

        if (!hasIndex(index, values)) {
            return false;
        }

        if (isLastKey) {
            return true;
        }

        return values.get(index).isKeyPresent(getNextXpath(xpath));
    }

    private static int getKey(String xpath) {
        String key;
        if (isLastKey(xpath)) {
            key = xpath;
        } else {
            key = xpath.substring(0, xpath.indexOf('/'));
        }

        try {
            return Integer.parseInt(key);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("List index %s is invalid, expected an integer.".formatted(key), e);
        }
    }

    @Override
    public NodeType getType() {
        return NodeType.LIST;
    }

    @Override
    public Optional<Node> get(String key) {
        throw new ClassCastException("get(key) not implemented by ObjectNode");
    }

    @Override
    public Optional<Node> get(int index) {
        if (values.size() > index) {
            return Optional.of(values.get(index));
        }
        return Optional.empty();
    }
}
