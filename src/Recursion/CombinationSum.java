package Recursion;

import java.util.*;

public class CombinationSum {
    public static void main(String[] args) {
        System.out.println(combinationSum(new int[]{2,3,5},8));
    }
    static Set<List<Integer>> ans;
    public static void solve(int[] nums, int target, int sum, List<Integer> temp){
        if(sum==target){
            List<Integer> aa = new ArrayList<>(temp);
            Collections.sort(aa);
            if(!ans.contains(aa))
                ans.add(new ArrayList<>(aa));
            return;
        }
        if(sum>target) return;

        for(int i = 0; i< nums.length; i++){
            sum += nums[i];
            temp.add(nums[i]);

            solve(nums,target,sum,temp);

            temp.remove(temp.size()-1);
            sum -= nums[i];
        }
    }
    public static List<List<Integer>> combinationSum(int[] nums, int target) {
        ans = new HashSet<>();
        solve(nums,target,0,new ArrayList<>());
        return new ArrayList<>(ans);
    }
}
