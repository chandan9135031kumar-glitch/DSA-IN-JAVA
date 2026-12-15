class Solution {
    public int maximumCount(int[] nums) {
        int poscount=0;
        int negcount=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(nums[i]>0){
                poscount++;
            }
            else if(nums[i]<0){
                negcount++;
            }
        }
        if(poscount>negcount){
            return poscount;
        }
        else{
            return negcount;
        }
        
    }
}