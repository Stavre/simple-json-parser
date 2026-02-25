package com.stavre.simple.json.parser;

import static org.assertj.core.api.Assertions.assertThat;

import com.stavre.simple.json.parser.nodes.Node;
import com.stavre.simple.json.parser.nodes.ObjectNode;
import com.stavre.simple.json.parser.nodes.StringNode;
import com.stavre.simple.json.parser.nodes.NumberNode;
import com.stavre.simple.json.parser.nodes.NullNode;
import com.stavre.simple.json.parser.nodes.BooleanNode;
import org.junit.jupiter.api.Test;
import com.stavre.simple.json.parser.tokens.BooleanToken;
import com.stavre.simple.json.parser.tokens.NumberToken;
import com.stavre.simple.json.parser.tokens.StringToken;
import com.stavre.simple.json.parser.tokens.Tokenizer;
import java.math.BigDecimal;
import java.util.Map;

class ParserTests {

    @Test
    void positiveTest1() {
        String json = " { \"a\": \"qwe\", \"b\": 12, \"c\":null, \"d\":false} ";
        Node node = Parser.parse(Tokenizer.tokenize(json));
        Node expected = new ObjectNode(Map.of("a", new StringNode(new StringToken("qwe")),
                "b", new NumberNode(new NumberToken("12")),
                "c", new NullNode(),
                "d", new BooleanNode(new BooleanToken("false"))));
        assertThat(expected).isEqualTo(node);
    }

    @Test
    void positiveTest11() {
        String json = " { \"b\": 12 } ";
        Node node = Parser.parse(Tokenizer.tokenize(json));
        Node expected = new ObjectNode(Map.of(
                "b", new NumberNode(new NumberToken("12")))
        );

        assertThat(expected).isEqualTo(node);
    }

    //    @Test
    //    public void positiveTest2() {
    //        String json = " { \"a\": \"qwe\" } ";
    //        Node node = Parser.parse(Tokenizer.tokenize(json));
    //        System.out.println(node);
    //    }
    //    @Test
    //    public void positiveTest3() {
    //        String json = "{\"a\":[\"qwe\",null,false,12.4,-0.1e4]}";
    //        Node node = Parser.parse(Tokenizer.tokenize(json));
    //        System.out.println(node);
    //    }
    //    @Test
    //    public void positiveTest4() {
    //        String json = "{\"a\": { \"b\" : false } }";
    //        Parser.parse(Tokenizer.tokenize(json));
    //    }
    //    @Test
    //    public void positiveTest5() {
    //        String json = "{\"a\": {\"b\" :{\"c\":[\"a\", \"b\", [{\"o\":23}]]}} }";
    //        Node node = Parser.parse(Tokenizer.tokenize(json));
    //    }

    @Test
    void positiveTest6() {
        String json = "{\"a\": {\"b\" :[\"a\", \"b\"]}}";
        Node node = Parser.parse(Tokenizer.tokenize(json));
        assertThat(node.isKeyPresent("a/b/0")).isTrue();
    }

    @Test
    void positiveTest7() {
        String json = "{\"a\": { \"b\" : false } }";
        Node node = Parser.parse(Tokenizer.tokenize(json));

        assertThat(node.isKeyPresent("a/b")).isTrue();
    }

    @Test
    void positiveTest8() {
        String json = "{\"a\": { \"b\" : {\"c\" : {} } }, \"b\" : 12.3 }";
        Node node = Parser.parse(Tokenizer.tokenize(json));

        assertThat(node.isKeyPresent("a/b/c")).isTrue();
    }

    @Test
    void positiveTest9() {
        String json = "{\"a\": { \"b\" : {\"c\" : {} } }, \"b\" : 12.3 }";
        Node node = Parser.parse(Tokenizer.tokenize(json));

        assertThat(new BigDecimal("12.3")).isEqualTo(node.get("b").get().asNumber().get());
    }
}
