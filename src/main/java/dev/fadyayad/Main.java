package dev.fadyayad;

import org.junit.Assert;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static int maxSubarrayLength(int[] nums, int k) {
        int maxLength = 0;
        Map<Integer, Integer> map = new HashMap<>();
        int l=0;
        int freq;

        for (int i=0; i<nums.length; i++){
            map.putIfAbsent(nums[i], 0);
            freq = map.get(nums[i]) + 1;
            map.put(nums[i], freq);

            while (map.get(nums[i]) > k){
                map.put(nums[l], map.get(nums[l]) - 1);
                l++;
            }

            maxLength = Math.max(maxLength, i - l + 1);
        }
        return maxLength;
        // [1,2,3,1,2,3,1,2]
        //  l.....i
    }
    public static void main(String[] args) {
        Assert.assertEquals(6, maxSubarrayLength(new int[]{1,2,3,1,2,3,1,2}, 2));
        Assert.assertEquals(2, maxSubarrayLength(new int[]{1,2,1,2,1,2,1,2}, 1));
        Assert.assertEquals(4, maxSubarrayLength(new int[]{5,5,5,5,5,5,5}, 4));
    }
}