package com.example.agent.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BubbleSortTest {

    @Test
    void sortNormalArray() {
        int[] input = {5, 3, 8, 1, 2};
        int[] expected = {1, 2, 3, 5, 8};
        assertArrayEquals(expected, BubbleSort.sort(input));
    }

    @Test
    void sortAlreadySorted() {
        int[] input = {1, 2, 3, 4, 5};
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, BubbleSort.sort(input));
    }

    @Test
    void sortReverseSorted() {
        int[] input = {5, 4, 3, 2, 1};
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, BubbleSort.sort(input));
    }

    @Test
    void sortWithDuplicates() {
        int[] input = {3, 1, 2, 3, 1};
        assertArrayEquals(new int[]{1, 1, 2, 3, 3}, BubbleSort.sort(input));
    }

    @Test
    void sortSingleElement() {
        int[] input = {42};
        assertArrayEquals(new int[]{42}, BubbleSort.sort(input));
    }

    @Test
    void sortEmptyArray() {
        int[] input = {};
        assertArrayEquals(new int[]{}, BubbleSort.sort(input));
    }

    @Test
    void sortNullArray() {
        assertNull(BubbleSort.sort(null));
    }

    @Test
    void sortWithNegativeNumbers() {
        int[] input = {-3, 5, -1, 0, 2};
        assertArrayEquals(new int[]{-3, -1, 0, 2, 5}, BubbleSort.sort(input));
    }

    @Test
    void sortDoesNotModifyOriginal() {
        int[] input = {3, 1, 2};
        BubbleSort.sort(input);
        assertArrayEquals(new int[]{3, 1, 2}, input);
    }
}
