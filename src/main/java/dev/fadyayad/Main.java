package dev.fadyayad;


import java.util.Arrays;

public class Main {

    public static int characterReplacement(String s, int k) {
        int res = 0;
        int maxFreq = 0;
        int[] counts = new int[26];
        int l = 0;
        for (int i=0; i<s.length(); i++){
            counts[s.charAt(i) - 'A']++;
            maxFreq = Arrays.stream(counts).max().getAsInt();

            while ((i-l+1) - maxFreq > k){
             counts[s.charAt(l) - 'A']--;
             l++;
             maxFreq = Arrays.stream(counts).max().getAsInt();
            }

            res = Math.max(res, i - l + 1);
        }

        return res;

        // AABAB k=2
        // i
    }

    public static void main(String[] args) {
        System.out.println(characterReplacement("ABAB", 2));
    }
}