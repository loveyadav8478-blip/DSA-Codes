package Graph;

import java.util.*;

public class TheLakes {
    static class Pair {
        int i;
        int j;
        Pair(int i, int j) {
            this.i = i;
            this.j = j;
        }
    }

    public static void dfs(Pair p, int[][] nums, int[][] visited, int[][] dir, int[] calculatedDepth) {
        int m = nums.length, n = nums[0].length;
        int i = p.i, j = p.j;
        visited[i][j] = 1;
        calculatedDepth[0] += nums[i][j];
        for (int[] d : dir) {
            int ni = i + d[0], nj = j + d[1];
            if(ni>=0 && nj>=0 && ni<m && nj<n && visited[ni][nj]==0 && nums[ni][nj]!=0){
                dfs(new Pair(ni,nj),nums,visited,dir,calculatedDepth);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- != 0) {
            int m = sc.nextInt();
            int n = sc.nextInt();
            int[][] nums = new int[m][n];
            int[][] visited = new int[m][n];
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    nums[i][j] = sc.nextInt();
                }
            }
            int[][] dir = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
            int maxDepth = Integer.MIN_VALUE;
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    int[] calculatedDepth = {0};
                    if (visited[i][j] == 0 && nums[i][j] != 0) {
                        dfs(new Pair(i,j),nums,visited,dir,calculatedDepth);
                        maxDepth = Math.max(maxDepth,calculatedDepth[0]);
                    }
                }
            }
            if (maxDepth == Integer.MIN_VALUE) System.out.println(0);
            else System.out.println(maxDepth);
        }
        sc.close();
    }
}
