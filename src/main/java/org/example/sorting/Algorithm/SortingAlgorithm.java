package org.example.sorting.Algorithm;


import java.util.List;

public interface SortingAlgorithm {
    /**
     * Sorts and returns a new list containing the sorted values.
     * Implementations should not rely on external state.
     */
    List<Integer> sort(List<Integer> input);
}
