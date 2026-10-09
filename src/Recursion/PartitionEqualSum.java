package Recursion;

import java.util.*;

public class PartitionEqualSum {
    static List<Integer> temp;
    static boolean[] bool = {false};
    static List<List<Integer>> ans;

    static void solve(int[] nums, int idx, boolean[] bool, Set<Integer> st){

        if(idx>=nums.length){
            int sum = 0;
            ans.add(new ArrayList<>(temp));
            for(int e : temp) sum += e;
            if(st.contains(sum)) {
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
        ans = new ArrayList<>();

        solve(nums,0,bool,new HashSet<>());

        System.out.println(ans);

        return bool[0];
    }

    public static void main(String[] args) {
        System.out.println(equalPartition(new int[]{9, 6, 4, 10, 7, 10, 6, 3, 4}));
//        System.out.println(ans);
    }
}
