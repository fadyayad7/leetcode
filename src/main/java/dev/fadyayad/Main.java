package dev.fadyayad;


import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Main {

    public static int characterReplacement(String s, int k) {
        int res = 0;
        int maxFreq;
        Map<Character, Integer> counts = new HashMap<>();
        int l = 0;
        for (int i=0; i<s.length(); i++){
            counts.put(s.charAt(i), counts.getOrDefault(s.charAt(i), 0) + 1);
            maxFreq = counts.values().stream().max(Integer::compareTo).get();

            while ((i-l+1) - maxFreq > k){
                counts.put(s.charAt(l), counts.getOrDefault(s.charAt(l), 0) - 1);
                l++;
            }

            res = Math.max(res, i - l + 1);
        }

        return res;

        // AABAB k=2
        // i
    }

    public static void main(String[] args) {
        System.out.println(characterReplacement("AABABBA", 1));
    }
}