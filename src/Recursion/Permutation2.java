package Recursion;

import java.util.*;

public class Permutation2 {
    static List<Integer> temp;

    public static void compute(int[] nums, List<List<Integer>> ans, Map<Integer, Integer> m, int idx) {
        if (idx >= nums.length) {
            if (!ans.contains(temp))
                ans.add(new ArrayList<>(temp));
            return;
        }
        for (int k : m.keySet()) {
            if (m.get(k) > 0) {
                temp.add(k);
                int freq = m.get(k);

                m.put(k, freq - 1);

                compute(nums, ans, m, idx + 1);

                temp.remove(temp.size() - 1);
                m.put(k, freq);
            }
        }
    }

    static public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        temp = new ArrayList<>();
        Map<Integer, Integer> m = new HashMap<>();
        for (int e : nums)
            m.put(e, m.getOrDefault(e, 0) + 1);
        compute(nums, ans, m, 0);
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(permuteUnique(new int[]{-1, 2, -1, 2, 1, -1, 2, 1}));
    }
//    public void solve(int[] nums, List<List<Integer>> ans, int idx){
//        if(idx>=nums.length){
//            List<Integer> a = new ArrayList<>();
//            for(int e : nums){
//                a.add(e);
//            }
//            ans.add(a);
//            return;
//        }
//        for(int i = idx; i<nums.length; i++){
//            swap(nums,idx,i);
//            solve(nums,ans,idx+1);
//            swap(nums,idx,i);
//        }
//    }
//    public List<List<Integer>> permuteUnique(int[] nums) {
//        List<List<Integer>> ans = new ArrayList<>();
//        solve(nums,ans,0);
//        System.out.println(ans);
//        ans.sort(new Comparator<List<Integer>>()  {
//            @Override
//            public int compare(List<Integer> o1, List<Integer> o2) {
//                int[] a = o1.stream().mapToInt(Integer::intValue).toArray();
//                int[] b = o2.stream().mapToInt(Integer::intValue).toArray();
//                return Arrays.compare(a,b);
//            }
//        });
//        List<List<Integer>> finalAns = new ArrayList<>();
//        for(int i = 0; i<ans.size()-1; i++){
//            int[] a = ans.get(i).stream().mapToInt(Integer::intValue).toArray();
//            int[] b = ans.get(i+1).stream().mapToInt(Integer::intValue).toArray();
//            if(!Arrays.equals(a,b)){
//                finalAns.add(ans.get(i));
//            }
//        }
//        if(finalAns.isEmpty()) {
//            finalAns.add(ans.get(0));
//        }
//        int[] a = ans.get(ans.size()-1).stream().mapToInt(Integer::intValue).toArray();
//        int[] b = finalAns.get(finalAns.size()-1).stream().mapToInt(Integer::intValue).toArray();
//        if(!Arrays.equals(a,b)) finalAns.add(ans.get(ans.size()-1));
//        return finalAns;
//    }
//    public void swap(int[] nums, int i, int j){
//        int t = nums[i];
//        nums[i] = nums[j];
//        nums[j] = t;
//    }
}
