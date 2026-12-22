import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class Solution {

        // // My approach
        public String[] sortPeople(String[] names, int[] heights) {
            Map<Integer, String> map = new HashMap<>();
    
            for(int i = 0; i < names.length; i++){
                map.put(heights[i], names[i]);
            }
    
            String[] sortedNames = new String[heights.length];
            int i = 0;
    
            List<Integer> keys = new ArrayList<>(map.keySet());
            Collections.sort(keys);
            
            for(Integer num: keys){
                sortedNames[i] = map.get(num);
                i++;
            }
    
            List<String> list = Arrays.asList(sortedNames);
            Collections.reverse(list);
    
            String[] array = list.toArray(new String[0]);
            return array;
        }


        // Better Approach
        public String[] sortPeopleOp(String[] names, int[] heights) {

                // Step 1: Store height -> name mapping
                Map<Integer, String> map = new HashMap<>();

                for (int i = 0; i < heights.length; i++) {
                    map.put(heights[i], names[i]);
                }

                // Step 2: Sort heights in descending order
                Integer[] sortedHeights = Arrays.stream(heights)
                        .boxed()
                        .toArray(Integer[]::new);

                Arrays.sort(sortedHeights, Collections.reverseOrder());

                // Step 3: Build the result using sorted heights
                String[] result = new String[names.length];

                for (int i = 0; i < sortedHeights.length; i++) {
                    result[i] = map.get(sortedHeights[i]);
                }

                return result;
            }
}


// confusion
/*
map.keySet() not map.keys() and it return set

how to sort keySet
1. Set<Integer> sortedKeys = new TreeSet<>(map.keySet());
System.out.println(sortedKeys);

2. List<Integer> keys = new ArrayList<>(map.keySet());
Collections.sort(keys);
System.out.println(keys);

3. List<Integer> keys = map.keySet()
                         .stream()
                         .sorted()
                         .toList();


Reversing a string array

1. Using Two Pointers (In-place) — Best for DSA

2. List<String> list = Arrays.asList(arr);
Collections.reverse(list);
System.out.println(Arrays.toString(arr));

3. Using Java Streams (Create a new reversed array)
String[] reversed = IntStream.range(0, arr.length)
        .mapToObj(i -> arr[arr.length - 1 - i])
        .toArray(String[]::new);

Important concept
Method	            Input
Arrays.toString()	Array
String.valueOf()	Object / primitive
String.join()	Iterable of Strings
Collections.reverse()	List
*/