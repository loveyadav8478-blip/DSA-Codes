package Recursion;

import java.io.IOException;
import java.util.*;

public class main {
    static Set<Integer> st = new HashSet<>();
    public static void solve(int n, int k, int idx, List<List<Integer>> ans, List<Integer> temp){
        if(temp.size()==k){
            ans.add(new ArrayList<>(temp));
            return;
        }
        for(int i = idx; i<=n; i++){

            if(st.contains(i)) continue;
            st.add(i);
            temp.add(i);
            idx++;
            solve(n,k,idx,ans,temp);
            temp.remove(temp.size()-1);
            st.remove(i);
        }
    }
    public static List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> ans = new ArrayList<>();
        solve(n,k,1,ans,new ArrayList<>());
        return ans;
    }

    public static void main(String[] args) throws IOException {
        System.out.println(combine(4,2));
    }
}
