package Recursion;

import java.util.*;

public class Subset2 {
    static List<Integer> temp;
    static boolean[] bool = {false};
    static int count = 0;

    static void solve(int[] nums, int idx, boolean[] bool, Set<Integer> st){

        if(idx>=nums.length){
            int sum = 0;
            for(int e : temp) sum += e;
            if(st.contains(sum)) {
                count++;
                bool[0] = true;
            }
            st.add(sum);
            return;
        }

        temp.add(nums[idx]);

        solve(nums,idx+1,bool,st);

        temp.remove(temp.size()-1);

        solve(nums,idx+1,bool,st);
    }
    static boolean equalPartition(int[] nums) {

        temp = new ArrayList<>();

        solve(nums,0,bool,new HashSet<>());

        return (bool[0] && count%2==0) ? true : false;
    }
    public static void main(String[] args) {
        System.out.println(equalPartition(new int[]{1, 5, 11, 5}));
    }

    public static void solve(int[] nums, List<List<Integer>> ans, int idx, List<Integer> temp){
        if(idx>=nums.length){
            ans.add(new ArrayList<>(temp));
            return;
        }
        int a = nums[idx];
        temp.add(a);
        solve(nums,ans,idx+1,temp);
        temp.remove(temp.size()-1);
        while(idx+1<nums.length && nums[idx]==nums[idx+1])
            idx++;
        solve(nums,ans,idx+1,temp);
    }
    public static List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        solve(nums,ans,0,new ArrayList<>());
        return ans;
    }

//    public static void main(String[] args) {
//        System.out.println(subsetsWithDup(new int[]{4,4,4,1,4}));
//    }
}
