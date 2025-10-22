package org.example.sorting.Algorithm;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component("selection")
public class SelectionSort implements SortingAlgorithm {
    @Override
    public List<Integer> sort(List<Integer> input) {
        List<Integer> arr = new ArrayList<>(input);
        int n = arr.size();
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr.get(j) < arr.get(minIndex)) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                int tmp = arr.get(i);
                arr.set(i, arr.get(minIndex));
                arr.set(minIndex, tmp);
            }
        }
        return arr;
    }
}
