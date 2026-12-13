import java.util.Arrays;

class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {

        int n = arr1.length;
        int m = arr2.length;

        int[] result = new int[n];
        boolean[] visited = new boolean[n];

        int k = 0;

        
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {

                if(arr1[j] == arr2[i]) {
                    result[k] = arr1[j];
                    k++;
                    visited[j] = true;
                }
            }
        }

        
        int start = k;

        for(int i = 0; i < n; i++) {
            if(!visited[i]) {
                result[k] = arr1[i];
                k++;
            }
        }

        
        Arrays.sort(result, start, n);

        return result;
    }
}