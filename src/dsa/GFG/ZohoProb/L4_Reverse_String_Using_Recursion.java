package dsa.GFG.ZohoProb;

public class L4_Reverse_String_Using_Recursion {
    public String reverseWords(String s) {
        String[] words = s.split("\\.+");
        return reverse(words, words.length - 1);
    }

    private String reverse(String[] words, int index) {

        if (index < 0) {
            return "";
        }

        String result = words[index];

        if (index > 0) {
            result += "." + reverse(words, index - 1);
        }

        return result;
    }
}
//
//Input: s = "i.like.this.program.very.much"
//Output: "much.very.program.this.like.i"
//Explanation: The words in the input string are reversed while maintaining the dots as separators, resulting in "much.very.program.this.like.i".