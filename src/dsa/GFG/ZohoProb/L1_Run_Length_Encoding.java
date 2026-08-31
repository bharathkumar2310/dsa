package dsa.GFG.ZohoProb;


//Input: s = aaaabbbccc
//Output: a4b3c3
public class L1_Run_Length_Encoding {
    public static String encode(String s) {
        // code here
        StringBuilder ans = new StringBuilder();
        int j = 0;

        while(j < s.length()) {
            char ch = s.charAt(j);
            int i = j + 1;
            int num = 1;
            while(i<s.length() && s.charAt(i) == s.charAt(j)) {
                num++;
                i++;
            }

            ans.append(ch);
            ans.append(num);
            j=i;


        }

        return ans.toString();
    }
}
