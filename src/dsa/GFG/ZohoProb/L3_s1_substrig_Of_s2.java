package dsa.GFG.ZohoProb;

public class L3_s1_substrig_Of_s2 {
    public boolean isSubSeq(String s1, String s2) {
        // code here
        int i =0;
        int j =0 ;

        while(j<s2.length() && i<s1.length()) {
            if(s1.charAt(i) == s2.charAt(j)) {
                i++;
                j++;
            }
            else {
                j++;
            }
        }

        return i==s1.length();
    }
}


//Input: s1 = "gksrek", s2 = "geeksforgeeks"
//Output: true
//Explanation: If we combine the bold character of "geeksforgeeks", it equals to s1. So s1 is a subsequence of s2.