package il.ac.tau.cs.software1.collections;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Collections;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> counter = new HashMap<>();
		for (Map<Character, Set<String>> dict : mapsList) {
    		for (Character c : dict.keySet()) {
				counter.putIfAbsent(c, new HashMap<>());
            		Map<String, Integer> wordCounts = counter.get(c);

            	for (String s : dict.get(c)) {
                	wordCounts.put(s, wordCounts.getOrDefault(s, 0) + 1);
            	}
    		}
		}

		Map<Character, Integer> result = new HashMap<>();
    		for (Character c : counter.keySet()) {
        		int maxCount = 0;
        	for (int count : counter.get(c).values()) {
            	if (count > maxCount) {
                	maxCount = count;
            }
        }
        result.put(c, maxCount);
    }

    return result;
}



	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		Comparator<Integer> comp = new Comparator<Integer>() {
    	@Override
    	public int compare(Integer a, Integer b) {
       	return Double.compare(Math.cos(a % p), Math.cos(b % p));
    	}
		};
		List<Integer> res = new ArrayList<>(lst);
		Collections.sort(res, comp);
		return res;
		
	}
}
