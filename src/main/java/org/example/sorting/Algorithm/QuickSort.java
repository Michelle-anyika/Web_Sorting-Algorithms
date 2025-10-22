package org.example.sorting.Algorithm;


import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component("quick")
public class QuickSort implements SortingAlgorithm {
    @Override
    public List<Integer> sort(List<Integer> input) {
        List<Integer> arr = new ArrayList<>(input);
        quickSort(arr, 0, arr.size() - 1);
        return arr;
    }

    private void quickSort(List<Integer> arr, int low, int high) {
        if (low < high) {
            int p = partition(arr, low, high);
            quickSort(arr, low, p - 1);
            quickSort(arr, p + 1, high);
        }
    }

    private int partition(List<Integer> arr, int low, int high) {
        int pivot = arr.get(high);
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr.get(j) <= pivot) {
                i++;
                int tmp = arr.get(i);
                arr.set(i, arr.get(j));
                arr.set(j, tmp);
            }
        }
        int tmp = arr.get(i + 1);
        arr.set(i + 1, arr.get(high));
        arr.set(high, tmp);
        return i + 1;
    }
}
