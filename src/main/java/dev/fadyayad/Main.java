package dev.fadyayad;

import org.junit.Assert;

import java.util.Arrays;

public class Main {

    public static int longestConsecutive(int[] nums) {
        int maxLength = 0;
        Arrays.sort(nums);
        int dupl = 0;

        int l=0;
        for (int i=0; i<nums.length; i++){

            if((i !=0) && (nums[i] - nums[i-1] > 1)){
                l = i;
                dupl=0;
                continue;
            }

            if ((i !=0) && (nums[i] == nums[i-1])) dupl++;

            maxLength = Math.max(maxLength, i - l + 1 - dupl);
        }

        return maxLength;
        // [100,4,200,1,3,2]
        // [1,2,3,4,100,200]
        // [0,1,1,2]
    }

    public static void main(String[] args) {
        Assert.assertEquals(4, longestConsecutive(new int[]{100,4,200,1,3,2}));
        Assert.assertEquals(9, longestConsecutive(new int[]{0,3,7,2,5,8,4,6,0,1}));
        Assert.assertEquals(3, longestConsecutive(new int[]{1,0,1,2}));
    }
}