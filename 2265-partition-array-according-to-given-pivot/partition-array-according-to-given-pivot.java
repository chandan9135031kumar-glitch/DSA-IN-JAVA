class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int n=nums.length;
        int []res=new int[n];
        int k=0;
        for(int i=0;i<n;i++){
            if(nums[i]<pivot){
               res[k]=nums[i];
               k++;
            }
        }
        for(int i=0;i<n;i++){
            if(nums[i]==pivot){
                res[k]=nums[i];
                k++;
            }
        }
        for(int i=0;i<n;i++){
            if(nums[i]>pivot){
                res[k]=nums[i];
                k++;
            }
        }
        return res;
    }
}