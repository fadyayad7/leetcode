package dev.fadyayad;

// permutation in a string


import java.util.HashMap;
import java.util.Map;

public class Main {

    public static boolean arrayEquals(int[] arr1, int[] arr2){
        for (int i=0; i<arr1.length; i++)
            if (arr1[i] != arr2[i])
                return false;
        return true;
    }

    public static boolean checkInclusion(String s1, String s2) {
        int n1 = s1.length();
        int n2 = s2.length();

        if (n1 > n2) return false;

        int[] s1Count = new int[26];
        for(char c: s1.toCharArray()){
            s1Count[c - 'a']++;
        }

        int[] windowCount = new int[26];
        for (int i=0; i<n2; i++){
            windowCount[s2.charAt(i) - 'a']++;
            if (i >= n1) {
                windowCount[s2.charAt(i - n1) - 'a']--;
            }

            if (arrayEquals(s1Count, windowCount)) {
                return true;
            }
        }

        return false;

        // ab --->> eidbaooo
    }

    public static void main(String[] args) {
        System.out.println(checkInclusion("ab", "eidbaooo"));
        System.out.println(checkInclusion("ab", "eidboaoo"));
    }
}