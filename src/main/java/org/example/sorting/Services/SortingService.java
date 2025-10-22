package org.example.sorting.Services;



import org.example.sorting.Model.DataSet;

import java.util.List;
import java.util.Optional;

public interface SortingService {
    List<Integer> sort(List<Integer> numbers, String algorithm);
    DataSet createDataSet(DataSet data);
    Optional<DataSet> getDataSet(Long id);
    List<DataSet> listAll();
    Optional<DataSet> updateDataSet(Long id, DataSet newData);
    boolean deleteDataSet(Long id);
}
