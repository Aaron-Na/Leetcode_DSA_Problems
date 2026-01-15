package src;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class minGame {
    public int [] numberGame(int [] nums){
    List <Integer> numbers = new ArrayList<>();
    for(int n: nums) numbers.add(n);

    List <Integer> arr = new ArrayList<>();

        while (numbers.size() >= 2) {
            int minx = Collections.min(numbers);
            numbers.remove(Integer.valueOf(minx));
            int miny = Collections.min(numbers);
            numbers.remove(Integer.valueOf(miny));
            arr.add(miny);
            arr.add(minx);

        }

    return arr.stream().mapToInt(Integer::intValue).toArray();
    }
}
