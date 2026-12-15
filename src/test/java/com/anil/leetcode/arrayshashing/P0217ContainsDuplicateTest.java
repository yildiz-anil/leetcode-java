package com.anil.leetcode.arrayshashing;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

public class P0217ContainsDuplicateTest {

    private final P0217ContainsDuplicate solution = new P0217ContainsDuplicate();

    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new int[] {1, 2, 3, 1}, true),
                Arguments.of(new int[] {1, 2, 3, 4}, false),
                Arguments.of(new int[] {1}, false));
    }

    @ParameterizedTest
    @MethodSource("cases")
    void containsDuplicate(int[] nums, boolean expected) {
        assertThat(solution.containsDuplicate(nums)).isEqualTo(expected);
    }

}
