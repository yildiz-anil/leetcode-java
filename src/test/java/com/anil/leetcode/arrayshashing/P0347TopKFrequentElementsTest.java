package com.anil.leetcode.arrayshashing;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class P0347TopKFrequentElementsTest {

    P0347TopKFrequentElements soution = new P0347TopKFrequentElements();

    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(
                        new int[]{4, 8, 8, 6, 8, 6},
                        2,
                        new int[]{8, 6}
                ),
                Arguments.of(
                        new int[]{1, 1, 1, 9},
                        1,
                        new int[]{1}
                ),
                Arguments.of(
                        new int[]{5},
                        1,
                        new int[]{5}
                )
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void returnsKMostFrequentElements(int[] nums, int k, int[] expected) {
        assertThat(soution.topKFrequent(nums, k)).containsExactlyInAnyOrder(expected);
    }

}
