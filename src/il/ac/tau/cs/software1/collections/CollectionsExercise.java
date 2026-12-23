package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Comparator;
import java.util.HashMap;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> counts = new HashMap<>();
		for (Map<Character, Set<String>> dict : mapsList) {
			for(Character key: dict.keySet()){
				if (counts.containsKey(key) == false){
					counts.put(key, new HashMap<>());
				}
				for(String string : dict.get(key)){
					Map<String, Integer> row = counts.get(key);
					if (row.containsKey(string))
						row.put(string, row.get(string) + 1);
					else 
						row.put(string, 1);
					}

				}

			}
		Map<Character, Integer> result = new HashMap<>();
		for (Character key : counts.keySet()) {
			int max = 0;
			for (Integer num : counts.get(key).values()) {
				if (num > max) {
					max = num;
				}
			}
			result.put(key, max);
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> copy  = new ArrayList<>(lst);
		Collections.sort (copy, new WeirdComparator(p));
		return copy;
	}
} 
class WeirdComparator implements Comparator<Integer> {
    private int p;

    public WeirdComparator(int p) {
        this.p = p;
    }

    @Override
    public int compare(Integer a, Integer b) {
        double scoreA = Math.cos(a%p);
        double scoreB = Math.cos(b%p);
        return Double.compare(scoreA, scoreB);
    }
}