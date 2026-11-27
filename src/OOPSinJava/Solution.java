package OOPSinJava;
import java.util.*;
//class Triplet{
//    int val;
//    int wt;
//    double vpu;
//    Triplet(int val, int wt, double vpu){
//        this.val = val;
//        this.wt = wt;
//        this.vpu = vpu;
//    }
//}
public class Solution {
//    void main() {
//        fractionalKnapsack(new int[]{500},new int[]{30},10);
//    }
//    public double fractionalKnapsack(int[] val, int[] wt, int capacity) {
//        List<Triplet> nap = new ArrayList<>();
//        int n = val.length;
//        for(int i = 0; i<n; i++){
//            nap.add(new Triplet(val[i],wt[i], (double)(val[i]/wt[i])));
//        }
//        nap.sort(new Comparator<>() {
//            @Override
//            public int compare(Triplet o1, Triplet o2) {
//                return Double.compare(o1.vpu, o2.vpu);
//            }
//        });
//
//        double totalVal = 0;
//        for(int i = nap.size()-1; i>=0 && capacity>0; i--){
//            OOPSinJava.Triplet t = nap.get(i);
//            int value = t.val;
//            int weight = t.wt;
//            double vpu = t.vpu;
//            if(capacity>=weight){
//                totalVal += (double) value;
//                capacity -= weight;
//            }
//            else {
//                double fraction = (double) capacity/weight;
//                totalVal += fraction*value;
//            }
//        }
//        return totalVal;
//    }
void main() {
    int[] nums = {1,2,34,4,5,6};
    int[] temp = Arrays.copyOfRange(nums,2,5);
    IO.println(Arrays.toString(temp));
//    Collections.reverse();
}
}