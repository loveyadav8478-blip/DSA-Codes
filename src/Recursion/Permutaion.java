package Recursion;
import java.util.*;
public class Permutaion {
    public static void solve(int[] nums, List<List<Integer>> ans, int idx,List<Integer> temp){
        if(idx>=nums.length){
            List<Integer> a = new ArrayList<>();
            for(int e : nums){
                a.add(e);
            }
            ans.add(a);
            return;
        }
        for(int i = idx; i< nums.length; i++){
            swap(nums,idx,i);
            solve(nums,ans,idx+1,temp);
            swap(nums,idx,i);
        }
    }
    public static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        solve(nums,ans,0,new ArrayList<>());
        return ans;
    }
    public static void swap(int[] nums, int i, int j){
        int t = nums[i];
        nums[i] = nums[j];
        nums[j] = t;
    }

    static void main() {
        System.out.println(permute(new int[]{1,2,3}));
    }
//    public static void main (String[] args) throws java.lang.Exception
//    {
//        Scanner sc = new Scanner(System.in);
//        int t = sc.nextInt();
//        while(t--!=0){
//            int n = sc.nextInt(), k  =sc.nextInt();
//            int[] nums = new int[n];
//            for(int i = 0; i<n; i++) nums[i] = sc.nextInt();
//            System.out.println(permute(nums,k));
//            System.out.println(permute(nums,k).size());
//        }
//
//    }
}
