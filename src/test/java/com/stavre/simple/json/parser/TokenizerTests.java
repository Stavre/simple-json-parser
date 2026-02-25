package com.stavre.simple.json.parser;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import com.stavre.simple.json.parser.tokens.Token;
import com.stavre.simple.json.parser.tokens.LeftCurlyBraceToken;
import com.stavre.simple.json.parser.tokens.RightCurlyBraceToken;
import com.stavre.simple.json.parser.tokens.SpaceToken;
import com.stavre.simple.json.parser.tokens.StringToken;
import com.stavre.simple.json.parser.tokens.ColonToken;
import com.stavre.simple.json.parser.tokens.NullToken;
import com.stavre.simple.json.parser.tokens.NumberToken;
import com.stavre.simple.json.parser.tokens.CommaToken;
import com.stavre.simple.json.parser.tokens.BooleanToken;
import com.stavre.simple.json.parser.tokens.LeftSquareBracketToken;
import com.stavre.simple.json.parser.tokens.RightSquareBracketToken;
import com.stavre.simple.json.parser.tokens.Tokenizer;
import java.util.List;

class TokenizerTests {

    @Test
    void positiveTest1() {
        String json = "{ \"abc\" : null }";
        List<Token> actual = Tokenizer.tokenize(json);
        List<Token> expected = List.of(
                new LeftCurlyBraceToken(),
                new SpaceToken(),
                new StringToken("abc"),
                new SpaceToken(),
                new ColonToken(),
                new SpaceToken(),
                new NullToken(),
                new SpaceToken(),
                new RightCurlyBraceToken()
        );

        assertThat(expected).isEqualTo(actual);
    }

    @Test
    void positiveTest2() {
        String json = "{\"abc\":null}";
        List<Token> actual = Tokenizer.tokenize(json);
        List<Token> expected = List.of(
                new LeftCurlyBraceToken(),
                new StringToken("abc"),
                new ColonToken(),
                new NullToken(),
                new RightCurlyBraceToken()
        );

        assertThat(expected).isEqualTo(actual);
    }

    @Test
    void positiveTest3() {
        String json = "{\"abc\":null,\t\"list\":\n[  \"gh\", 1, null,2.34,-0.78, true,\r\t\n false] }";
        List<Token> actual = Tokenizer.tokenize(json);
        List<Token> expected = List.of(
                new LeftCurlyBraceToken(), new StringToken("abc"), new ColonToken(),
                new NullToken(), new CommaToken(), new SpaceToken(),
                new StringToken("list"), new ColonToken(),
                new SpaceToken(), new LeftSquareBracketToken(),
                new SpaceToken(), new SpaceToken(), new StringToken("gh"),
                new CommaToken(), new SpaceToken(),
                new NumberToken("1"), new CommaToken(),
                new SpaceToken(), new NullToken(), new CommaToken(),
                new NumberToken("2.34"), new CommaToken(),
                new NumberToken("-0.78"), new CommaToken(),
                new SpaceToken(), new BooleanToken("true"),
                new CommaToken(), new SpaceToken(), new SpaceToken(),
                new SpaceToken(), new SpaceToken(), new BooleanToken("false"),
                new RightSquareBracketToken(), new SpaceToken(),
                new RightCurlyBraceToken()
        );

        assertThat(expected).isEqualTo(actual);
    }

    @Test
    void positiveTest4() {
        String json = "{\"a\":\"qwe\",\"b\":12,\"c\":null,\"d\":false}";
        List<Token> actual = Tokenizer.tokenize(json);
        List<Token> expected = List.of(
                new LeftCurlyBraceToken(),
                new StringToken("a"), new ColonToken(), new StringToken("qwe"),
                new CommaToken(),
                new StringToken("b"), new ColonToken(), new NumberToken("12"),
                new CommaToken(),
                new StringToken("c"), new ColonToken(), new NullToken(),
                new CommaToken(),
                new StringToken("d"), new ColonToken(), new BooleanToken("false"),
                new RightCurlyBraceToken()
        );

        assertThat(expected).isEqualTo(actual);
    }

    @Test
    void negativeTestBraces() {
        String json = "{\"abc\":null,\t\"list\":\n[  \"gh\", 1, null,2.34,-0.78, true,\r\t\n false] ";
        assertThrows(IllegalArgumentException.class, () -> Tokenizer.tokenize(json));
    }

    @Test
    void negativeTestInvalidToken() {
        String json = "{\"abc\":nulll,\t\"list\":\n[  \"gh\", 1, null,2.34,-0.78, true,\r\t\n false] }";
        assertThrows(IllegalArgumentException.class, () -> Tokenizer.tokenize(json));
    }
}
