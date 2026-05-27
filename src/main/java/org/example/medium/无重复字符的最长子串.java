package org.example.medium;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class 无重复字符的最长子串 {
    public static void main(String[] args) {
        String s = "pwwkew";
        System.out.println(lengthOfLongestSubstring(s));
    }

    public static int lengthOfLongestSubstring(String s) {
        if (s == null || s.length() == 0) return 0;
        Set<Character> map = new HashSet<>();
        int maxLength = 0;
        int MaxL = -1;
        int i = 0;
        for (int j = 0; j < s.length(); j++) {
            if (!map.contains(s.charAt(j))) {
                map.add(s.charAt(j));
                maxLength++;
            } else {
                while (map.contains(s.charAt(j))) {
                    map.remove(s.charAt(i));
                    maxLength--;
                    i++;
                }
                map.add(s.charAt(j));
                maxLength++;
            }
            if (maxLength > MaxL) {
                MaxL = maxLength;
            }
        }
        return MaxL;
    }
}