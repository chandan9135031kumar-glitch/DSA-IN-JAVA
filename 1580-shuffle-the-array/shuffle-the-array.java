class Solution {
    public int[] shuffle(int[] nums, int n) {
        int m=nums.length;
        int[] arr = new int[m];
        for(int i=0;i<n;i++){
            arr[2*i] = nums[i];
             arr[2*i+1] = nums[i+n];
        }
        return arr;
        
    }
}