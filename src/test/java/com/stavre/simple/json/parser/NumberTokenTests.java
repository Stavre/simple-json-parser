package com.stavre.simple.json.parser;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import com.stavre.simple.json.parser.tokens.NumberToken;
import com.stavre.simple.json.parser.tokens.Token;

class NumberTokenTests {

    @Test
    void validNumber1() {
        Token numberToken = new NumberToken("123");
        assertThat(numberToken.isValid()).isTrue();
    }

    @Test
    void validNumber2() {
        Token numberToken = new NumberToken("123.9");
        assertThat(numberToken.isValid()).isTrue();
    }

    @Test
    void validNumber3() {
        Token numberToken = new NumberToken("0.9");
        assertThat(numberToken.isValid()).isTrue();
    }

    @Test
    void validNumber4() {
        Token numberToken = new NumberToken("0");
        assertThat(numberToken.isValid()).isTrue();
    }

    @Test
    void validNumber5() {
        Token numberToken = new NumberToken("0.0");
        assertThat(numberToken.isValid()).isTrue();
    }

    @Test
    void validNumber6() {
        Token numberToken = new NumberToken("-0.01");
        assertThat(numberToken.isValid()).isTrue();
    }

    @Test
    void invalidNumber1() {
        Token numberToken = new NumberToken("-00");
        assertThat(numberToken.isValid()).isFalse();
    }

    @Test
    void invalidNumber2() {
        Token numberToken = new NumberToken("0,01");
        assertThat(numberToken.isValid()).isFalse();
    }

    @Test
    void invalidNumber3() {
        Token numberToken = new NumberToken("+2");
        assertThat(numberToken.isValid()).isFalse();
    }

    @Test
    void invalidNumber4() {
        Token numberToken = new NumberToken("2.-9");
        assertThat(numberToken.isValid()).isFalse();
    }

    @Test
    void invalidNumber5() {
        Token numberToken = new NumberToken("2.+9");
        assertThat(numberToken.isValid()).isFalse();
    }

    @Test
    void invalidNumber6() {
        Token numberToken = new NumberToken("2.");
        assertThat(numberToken.isValid()).isFalse();
    }

    @Test
    void invalidNumber7() {
        Token numberToken = new NumberToken("2..");
        assertThat(numberToken.isValid()).isFalse();
    }

    @Test
    void invalidNumber8() {
        Token numberToken = new NumberToken("2.0a");
        assertThat(numberToken.isValid()).isFalse();
    }
}
