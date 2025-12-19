package myPrograms;

import java.util.HashMap;
import java.util.Map;

public class MapKnowledge { 
	/*
	 * HashMap<K, V> in Java stores key-value pairs.
	 * 
	 * Keys are unique (no duplicates). Values can be duplicated. Allows null for
	 * one key and multiple null values. Not synchronized (use
	 * Collections.synchronizedMap() for thread safety).
	 */

	public static void main(String[] args) {
		// 1. Create a HashMap
		Map<String, Integer> map = new HashMap<>();

		// 2. put(K key, V value) - Add or update entries
		map.put("Apple", 3);
		map.put("Banana", 5);
		map.put("Orange", 2);
		System.out.println("Initial Map: " + map);

		// Updating value for an existing key
		map.put("Apple", 10); // replaces old value
		System.out.println("After updating Apple: " + map);

		// 3. get(Object key) - Retrieve value
		System.out.println("Value for 'Banana': " + map.get("Banana"));
		System.out.println("Value for 'Mango' (not present): " + map.get("Mango")); // null

		// 4. containsKey(Object key) & containsValue(Object value)
		System.out.println("Contains key 'Orange'? " + map.containsKey("Orange"));
		System.out.println("Contains value 5? " + map.containsValue(5));

		// 5. remove(Object key) - Remove by key
		map.remove("Banana");
		System.out.println("After removing Banana: " + map);

		// 6. remove(Object key, Object value) - Remove only if key maps to value
		map.remove("Apple", 5); // won't remove (value mismatch)
		map.remove("Apple", 10); // will remove
		System.out.println("After conditional remove: " + map);

		// 7. size() - Number of entries
		System.out.println("Map size: " + map.size());

		// 8. isEmpty() - Check if empty
		System.out.println("Is map empty? " + map.isEmpty());

		// 9. keySet() - Get all keys
		System.out.println("Keys: " + map.keySet());

		// 10. values() - Get all values
		System.out.println("Values: " + map.values());

		// 11. entrySet() - Get all key-value pairs
		map.put("Grapes", 7);
		map.put("Mango", 4);
		System.out.println("Entries: " + map.entrySet());

		// 12. forEach(BiConsumer) - Iterate
		
		System.out.println("Iterating with forEach:");
		map.forEach((key, value) -> System.out.println(key + " => " + value));

		// 13. getOrDefault(Object key, V defaultValue)
		System.out.println("Get 'Pineapple' or default: " + map.getOrDefault("Pineapple", 0));

		// 14. replace(K key, V value) - Replace value if key exists
		map.replace("Mango", 6);
		System.out.println("After replacing Mango: " + map);

		// 15. replace(K key, V oldValue, V newValue) - Conditional replace
		map.replace("Mango", 6, 8);
		System.out.println("After conditional replace: " + map);

		// 16. clear() - Remove all entries
		map.clear();
		System.out.println("After clear: " + map);
	}
}
