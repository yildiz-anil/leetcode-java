package com.anil.leetcode.arrayshashing;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class P0242ValidAnagramTest {
    private final P0242ValidAnagram solution = new P0242ValidAnagram();

    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of("computer", "table", false),
                Arguments.of("senator", "treason", true),
                Arguments.of("aab", "abb", false),
                Arguments.of("cat", "car", false));
    }

    @ParameterizedTest
    @MethodSource("cases")
    void isAnagram(String s, String t, boolean expected) {
        assertThat(solution.isAnagram(s, t)).isEqualTo(expected);
    }
}
