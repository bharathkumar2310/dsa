package dsa.GFG.ZohoProb;

public class L2_Print_Pattern {

    public void printPattern(String geeksforgeeks) {

        int len = geeksforgeeks.length();

        for(int i=0; i<len; i++) {
            for(int j=0; j<len; j++)  {
                if(j==i) {
                    System.out.print(geeksforgeeks.charAt(i));
                } else if(j == len-1-i) {
                    System.out.print(geeksforgeeks.charAt(len-1-i));
                } else {
                    System.out.print("");
                }
            }
            System.out.println();

        }
    }
}


