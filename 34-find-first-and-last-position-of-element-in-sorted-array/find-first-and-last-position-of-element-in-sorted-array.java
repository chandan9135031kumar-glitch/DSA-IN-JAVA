class Solution {
    public int[] searchRange(int[] nums, int target) {
        int n=nums.length;
        int []result=new int[2];
        int first=-1;
        int second=-1;
        int low=0;
        int high=n-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]==target){
                first=mid;
                high=mid-1;
            }
            else if(nums[mid]>target){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }  

        //now findinng the second last position int he array
              low=0;
              high=n-1;
          while(low<=high){
            int mid = low+(high-low)/2;
            if(nums[mid]==target){
                second=mid;
                low=mid+1;
            }
            else if(nums[mid]>target){
               high=mid-1;
            }
            else{
                low=mid+1;
            }
            
        }

          result[0] = first;
          result[1] = second;

      return result;
    }
}