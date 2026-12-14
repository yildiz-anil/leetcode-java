package com.anil.leetcode.arrayshashing;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.api.Test;

class P0001TwoSumTest {

    private final P0001TwoSum solution = new P0001TwoSum();

    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new int[] {2, 7, 11, 15}, 9, new int[] {0, 1}),
                Arguments.of(new int[] {3, 2, 4}, 6, new int[] {1, 2}),
                Arguments.of(new int[] {3, 3}, 6, new int[] {0, 1}),
                Arguments.of(new int[] {-3, 4, 3, 90}, 0, new int[] {0, 2}));
    }

    @ParameterizedTest
    @MethodSource("cases")
    void returnsIndicesOfTwoNumbersAddingUpToTarget(int[] nums, int target, int[] expected) {
        assertThat(solution.twoSum(nums, target)).containsExactly(expected);
    }

    @Test
    void throwsWhenNoSolution() {
        assertThatThrownBy(() -> solution.twoSum(new int[] {1, 2}, 10))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
