package com.stavre.simple.json.parser.nodes;

import lombok.EqualsAndHashCode;
import lombok.RequiredArgsConstructor;
import lombok.ToString;
import java.util.Map;
import java.util.Optional;

@ToString
@EqualsAndHashCode
@RequiredArgsConstructor
public class ObjectNode implements Node {

    private final Map<String, Node> values;

    @Override
    public NodeType getType() {
        return NodeType.OBJECT;
    }

    @Override
    public boolean isKeyPresent(String xpath) {
        int keyEndPos = xpath.indexOf('/');
        String key;
        if (keyEndPos == -1) {
            return values.containsKey(xpath);
        }

        key = xpath.substring(0, keyEndPos);

        if (!values.containsKey(key)) {
            return false;
        }

        String newXpath = xpath.substring(keyEndPos + 1);
        return values.get(key).isKeyPresent(newXpath);
    }

    @Override
    public Optional<Node> get(String key) {
        if (values.containsKey(key)) {
            return Optional.of(values.get(key));
        }
        return Optional.empty();
    }

    @Override
    public Optional<Node> get(int index) {
        throw new ClassCastException("get(index) not implemented by ObjectNode");
    }
}
