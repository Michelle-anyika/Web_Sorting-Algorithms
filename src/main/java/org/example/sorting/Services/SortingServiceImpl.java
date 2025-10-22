package org.example.sorting.Services;


import org.example.sorting.Algorithm.SortingAlgorithm;
import org.example.sorting.Model.DataSet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class SortingServiceImpl implements SortingService {

    private final Map<String, SortingAlgorithm> algorithms;
    private final Map<Long, DataSet> store = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    @Autowired
    public SortingServiceImpl(Map<String, SortingAlgorithm> algorithms) {
        // Spring injects (beanName -> bean)
        this.algorithms = algorithms;
    }

    @Override
    public List<Integer> sort(List<Integer> numbers, String algorithm) {
        if (numbers == null) return Collections.emptyList();
        SortingAlgorithm algo = algorithms.get(algorithm);
        if (algo == null) {
            // try lower-case key fallback
            algo = algorithms.get(algorithm.toLowerCase());
        }
        if (algo == null) {
            throw new IllegalArgumentException("Unsupported algorithm: " + algorithm +
                    ". Available: " + algorithms.keySet());
        }
        return algo.sort(numbers);
    }

    @Override
    public DataSet createDataSet(DataSet data) {
        Long id = idCounter.getAndIncrement();
        DataSet saved = new DataSet(id, data.getNumbers());
        store.put(id, saved);
        return saved;
    }

    @Override
    public Optional<DataSet> getDataSet(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<DataSet> listAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<DataSet> updateDataSet(Long id, DataSet newData) {
        DataSet existing = store.get(id);
        if (existing == null) return Optional.empty();
        existing.setNumbers(newData.getNumbers());
        return Optional.of(existing);
    }

    @Override
    public boolean deleteDataSet(Long id) {
        return store.remove(id) != null;
    }
}
