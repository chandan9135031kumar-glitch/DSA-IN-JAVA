class Solution {
    public int[] runningSum(int[] nums) {
        int n=nums.length;
        int k=0,sum=0;
        int []result= new int[n];
        for(int i=0;i<n;i++){
            sum=sum+nums[i];
            result[k]=sum;
            k++;
        }
        return result;
    }
}