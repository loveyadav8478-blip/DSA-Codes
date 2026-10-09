package Recursion;
import java.util.*;
public class GenerateParenthesis {
    public static void main(String[] args) {
        System.out.println(generateParenthesis(3));
    }
    public static void helper(List<String> ans, int n, int countOpen, int countClose, StringBuilder s){
        if(s.length()==2*n){
            ans.add(s.toString());
            return;
        }
        if(countOpen<n){
            helper(ans,n,countOpen+1,countClose,s.append('('));
            s.deleteCharAt(s.length()-1);
        }
        if(countClose<countOpen){
            helper(ans,n,countOpen,countClose+1,s.append(')'));
            s.deleteCharAt(s.length()-1);
        }
    }
    public static List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        helper(ans,n,0,0,new StringBuilder());
        return ans;
    }
}
