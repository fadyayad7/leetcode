package dev.fadyayad;

import org.junit.Assert;

import java.util.HashSet;
import java.util.Set;

public class Main {

    public static int lengthOfLongestSubstring(String s) {

        int res = 0;
        Set<Character> set = new HashSet<>();
        int l=0;

        for (int i=0; i<s.length(); i++){

            while (set.contains(s.charAt(i))){
                set.remove(s.charAt(l));
                l++;
            }

            set.add(s.charAt(i));
            res = Math.max(res, i - l + 1);
        }

        return res;

        // abcabcbb
        // l..i
    }

    public static void main(String[] args) {
        String s = "pwwkew";
        int result = lengthOfLongestSubstring(s);

        Assert.assertEquals(3, result);

    }
}