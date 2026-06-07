package dev.fadyayad;

import org.junit.Assert;

import java.util.HashMap;
import java.util.Map;

public class Main {

    public static int[] twoSum(int[] nums, int target) {

        Map<Integer, Integer> complementaryMap = new HashMap<>();
        int complementary = 0;

        for (int i=0; i<nums.length; i++){
            complementary = target - nums[i];
            if (complementaryMap.containsKey(complementary)){
                return new int[]{complementaryMap.get(complementary), i};
            }

            complementaryMap.put(nums[i], i);
        }

        return new int[]{0, 0};

        // [2,7,11,15], target = 9
        // 2 -> 7 , 7 -> 2, 11 -> -2, 15 -> -6
    }

    public static void main(String[] args) {
        Assert.assertArrayEquals(new int[]{0, 1}, twoSum(new int[]{2, 7, 11, 15}, 9));
        Assert.assertArrayEquals(new int[]{1, 2}, twoSum(new int[]{3,2,4}, 6));
        Assert.assertArrayEquals(new int[]{0, 1}, twoSum(new int[]{3,3}, 6));
    }
}