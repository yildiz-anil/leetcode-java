package com.anil.leetcode.arrayshashing;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class P0049GroupAnagramsTest {
    private final P0049GroupAnagrams solution = new P0049GroupAnagrams();

    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(
                        new String[]{"eat", "tea", "tan", "ate", "nat", "bat"},
                        List.of(List.of("eat", "tea", "ate"), List.of("tan", "nat"), List.of("bat"))),
                Arguments.of(
                        new String[]{"a"},
                        List.of(List.of("a"))),
                Arguments.of(
                        new String[]{""},
                        List.of(List.of("")))
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void groupAnagrams(String[] strs, List<List<String>> expected) {
        assertThat(solution.groupAnagrams(strs)).containsExactlyInAnyOrderElementsOf(expected);
    }

}
