package dev.fadyayad;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        int l, r, sum;

        for (int i=0; i<nums.length - 2; i++){
            if (nums[i] > 0)
                break;

            if ((i > 0) && (nums[i] == nums[i-1]))
                continue;

            l = i+1;
            r = nums.length - 1;

            while (l<r) {
                sum = nums[i] + nums[l] + nums[r];
                if (sum == 0){
                    result.add(Arrays.asList(nums[i], nums[l], nums[r]));
                    while(l<r && nums[r] == nums[r-1]) r--;
                    while(l<r && nums[l] == nums[l+1]) l++;
                    r--;
                    l++;
                } else if (sum<0) {
                    l++;
                } else {
                    r--;
                }
            }

        }

        return result;
        // [-1,0,1,2,-1,-4]
    }

    public static void main(String[] args) {
        System.out.println(threeSum(new int[]{-1,0,1,2,-1,-4}));
        System.out.println(threeSum(new int[]{1,2,0,1,0,0,0,0}));

        // 1,2,0,1,0,0,0,0
        // 0,0,0,0,0,1,1,2
    }
}