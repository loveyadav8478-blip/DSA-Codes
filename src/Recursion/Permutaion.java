package Recursion;
import java.util.*;
public class Permutaion {
    public static void solve(int[] nums, List<List<Integer>> ans, int idx, int k, List<Integer> temp){
        if(idx>=nums.length){
            List<Integer> a = new ArrayList<>();
            for(int e : nums){
                a.add(e);
            }
            ans.add(a);
            return;
        }
        for(int i = idx; i<k; i++){
            swap(nums,idx,i);
            solve(nums,ans,idx+1,k,temp);
            swap(nums,idx,i);
        }
    }
    public static List<List<Integer>> permute(int[] nums, int k) {
        List<List<Integer>> ans = new ArrayList<>();
        solve(nums,ans,0,k,new ArrayList<>());
        return ans;
    }
    public static void swap(int[] nums, int i, int j){
        int t = nums[i];
        nums[i] = nums[j];
        nums[j] = t;
    }
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t--!=0){
            int n = sc.nextInt(), k  =sc.nextInt();
            int[] nums = new int[n];
            for(int i = 0; i<n; i++) nums[i] = sc.nextInt();
            System.out.println(permute(nums,k));
            System.out.println(permute(nums,k).size());
        }

    }
}
