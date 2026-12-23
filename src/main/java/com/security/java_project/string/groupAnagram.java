package com.security.java_project.string;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class groupAnagram {

    public static List<List<String>> groupAnagrams(String[] strs) {

        Map<String, List<String>> map = new HashMap<>();

        for (String s : strs) {

            int[] freq = new int[26];

            // Calculate character frequency
            for (char c : s.toCharArray()) {
                freq[c - 'a']++;
            }

            // Generate unique frequency key
            StringBuilder key = new StringBuilder();

            for (int count : freq) {
                key.append(count).append("#");
            }

            // Create group if key doesn't exist
            map.putIfAbsent(key.toString(), new ArrayList<>());

            // Add string to its group
            map.get(key.toString()).add(s);
        }

        return new ArrayList<>(map.values());
    }

    public static void main(String[] args) {

        String[] strs = {
                "eat", "tea", "tan", "ate", "nat", "bat"
        };

        List<List<String>> result = groupAnagrams(strs);

        System.out.println("Grouped Anagrams:");

        for (List<String> group : result) {
            System.out.println(group);
        }
    }
}
