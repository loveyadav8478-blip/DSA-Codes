package BackTracking;
import java.util.*;
public class NonDecSubSeq {
    void main() {
        IO.println(findSubsequences(new int[]{4,6,7,7}));
    }
    public void solve(int i, int[] nums, List<List<Integer>> ans, List<Integer> temp){
        if(i==nums.length){
            if(temp.size()>1){
                ans.add(new ArrayList<>(temp));
            }
            return;
        }
        if(temp.isEmpty() || (temp.getLast()<=nums[i])){
            temp.add(nums[i]);
            solve(i+1,nums,ans,temp);
            temp.removeLast();
        }
        solve(i+1,nums,ans,temp);
        temp.removeLast();
    }
    public List<List<Integer>> findSubsequences(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        solve(0,nums,ans,new ArrayList<>());
        return ans;
    }
}
