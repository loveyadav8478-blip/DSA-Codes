package slidingWindow;
import java.util.*;
public class Weekly {
    public static void main(String[] args) {
        Long ans = (long) -1;
        System.out.println(shortestBeautifulSubstring("100011001",3));
        System.out.println(Integer.MAX_VALUE);
    }
    public static int countValidSubarrays(int[] nums, int x) {
        int n = nums.length;
        int count = 0;
        for(int i = 0; i<n; i++){
            int sum = 0;
            for(int j = i; j<n; j++){
                sum += nums[j];
                String s = String.valueOf(sum);
                if(s.charAt(0)-'0'==x && s.charAt(s.length()-1)-'0'==x){
                    count++;
                }
//                else{
//                    break;
//                }
            }
        }
        return count;
    }
    public static String shortestBeautifulSubstring(String s, int k) {
        int n = s.length();
        int min = Integer.MAX_VALUE;
        Map<Character,Integer> m = new HashMap<>();
        int i = 0;
        int j = 0;
        StringBuilder sb = new StringBuilder();
        while(j<n){
            m.put(s.charAt(j),m.getOrDefault(s.charAt(j),0)+1);
            while(m.containsKey('1') && m.get('1')==k){
                if(min>j-i+1){
                    min = Math.min(min,j-i+1);
                    sb = new StringBuilder();
                    sb.append(s, i, j+1);
                }
                else if(min==j-i+1){
                    int res = sb.toString().compareTo(s.substring(i,j+1));
                    if(res>0){
                        sb = new StringBuilder(s.substring(i,j+1));
                    }
                }
                m.put(s.charAt(i),m.get(s.charAt(i))-1);
                if(m.get(s.charAt(i))==0){
                    m.remove(s.charAt(i));
                }
                i++;
            }
            j++;
        }
        return sb.toString();
    }
}
