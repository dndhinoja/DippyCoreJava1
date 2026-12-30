package dippy.com.dp.corejava.java8.practice;

import java.util.Stack;

public class LongestSubString {
    public static void main(String[] args) {
        LongestSubString longestSubString = new LongestSubString();
        int a= longestSubString.lengthOfLongestSubstring("abcabcbe");
        System.out.println(a);
    }
    public int lengthOfLongestSubstring(String s) {
        char[] sArray = s.toCharArray();
        int size = 0;

        Stack<Character> stack = new Stack<>();
        for(int i = 0; i< sArray.length; i++){

            if(!stack.contains(sArray[i])){
                stack.push(sArray[i]);
            }
            else {
                if (size < stack.size())
                    size = stack.size();
                stack = new Stack<>();
                i--;
            }
        }
        return size;
    }
}
