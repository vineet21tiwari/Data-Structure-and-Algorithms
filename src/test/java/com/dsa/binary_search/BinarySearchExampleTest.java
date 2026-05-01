package com.dsa.binary_search;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class BinarySearchExampleTest {

    @Test
    void shouldFindTargetIndex() {
        BinarySearchExample solution = new BinarySearchExample();
        assertEquals(3, solution.search(new int[]{1,3,5,7,9}, 7));
    }
}
