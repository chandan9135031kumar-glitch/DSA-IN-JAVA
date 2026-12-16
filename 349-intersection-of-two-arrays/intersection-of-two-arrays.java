class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
          //insertingg the all element of the nums1
             HashSet <Integer>set=new HashSet<>();
          for(int i=0;i<nums1.length;i++){
              set.add(nums1[i]);
            }
          //now insering the elment of the nums2 element

          HashSet <Integer> result =new HashSet<>();

          for(int j=0; j<nums2.length; j++){
               if(set.contains(nums2[j])){
                result.add(nums2[j]);
               }
            }
            return
        result.stream().mapToInt(Integer::intValue).toArray();
    }
}