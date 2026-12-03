class Solution {
    public boolean isAnagram(String s, String t) {
        int n=s.length();
        int m=t.length();
        char []str1=s.toCharArray();
        char []str2=t.toCharArray();
         if(n!=m){
            return false;
        }
        else{
            Arrays.sort(str1);
            Arrays.sort(str2);

            if(Arrays.equals(str1,str2)){
                return true;
            }
            else{
                return false;
            }
        }
        
    }
}