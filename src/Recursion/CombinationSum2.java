package Recursion;

import java.util.*;

public class CombinationSum2 {
    public static void main(String[] args) {
        System.out.println(combinationSum2(new int[]{10,1,2,7,6,1,5},8));
    }
    public static void solve(int[] nums, int[] visited, int sum,int idx,List<Integer> temp, Set<List<Integer>> ans, int target){
        if(sum==target){
            List<Integer> a = new ArrayList<>(temp);
            Collections.sort(a);
            if(!ans.contains(a))
                ans.add(a);
            return;
        }
        if(sum>target) return;
        for(int i=idx; i< nums.length; i++){
            if(nums[i]>target) continue;
            if(visited[i]!=0) continue;
            visited[i] = 1;
            sum += nums[i];
            temp.add(nums[i]);

            solve(nums,visited,sum,i+1,temp,ans,target);

            temp.remove(temp.size()-1);
            visited[i] = 0;
            sum -= nums[i];
        }
    }
    public static List<List<Integer>> combinationSum2(int[] nums, int target) {
        int n = nums.length;
        Set<List<Integer>> ans = new HashSet<>();
        int[] visited = new int[n];
        solve(nums,visited,0,0, new ArrayList<>(),ans,target);
        return new ArrayList<>(ans);
    }
}
