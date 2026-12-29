class Solution {
    public int countDigitOccurrences(int[] nums, int digit) {
        int n=nums.length;
        int count=0;
        for(int i=0;i<n;i++){
              int last=nums[i];
              while(last!=0){
                   int rem=last%10;
                    if(rem==digit){
                       count++;
                    }
                    last=last/10;
                }
            }
        return count;
        
    }
}