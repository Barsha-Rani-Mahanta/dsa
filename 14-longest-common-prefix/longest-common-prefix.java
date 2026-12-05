public class Solution {
    public String longestCommonPrefix(String[] strs) {
        String s1 = strs[0]; 
        for(int i=0;i<s1.length();i++){
            char ch = s1.charAt(i); //store each character of string 1
            for(int j =1;j<strs.length;j++){ //checks other string
                if(i >= strs[j].length() || strs[j].charAt(i) != ch){
                    return s1.substring(0,i);
                }
            }
        }
        return s1;
    }
}