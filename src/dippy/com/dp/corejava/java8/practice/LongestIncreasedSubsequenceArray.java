package dippy.com.dp.corejava.java8.practice;

import java.util.Stack;

public class LongestIncreasedSubsequenceArray {
    public static void main(String[] args) {
        LongestIncreasedSubsequenceArray longestIncreasedSubsequenceArray = new LongestIncreasedSubsequenceArray();
        int[] nums = {0,1,0,3,2,3};
        int l = longestIncreasedSubsequenceArray.lengthOfLIS(nums);
        System.out.println(l);
    }
    public int lengthOfLIS(int[] nums) {
//        Stack<Integer> strictlyIncreasedstack = new Stack<>();
//        int longestIncreasedSubsequenceArray = 0;
//
//        for (int i = 0; i < nums.length; i++) {
//            strictlyIncreasedstack = new Stack<>();
//            strictlyIncreasedstack.push(nums[i]);
//            for(int j = i+1; j< nums.length; j++) {
//                if (!strictlyIncreasedstack.isEmpty() && strictlyIncreasedstack.peek() < nums[j]){
//                    strictlyIncreasedstack.push(nums[j]);
//                    continue;
//                }
//            }
//            if(longestIncreasedSubsequenceArray<strictlyIncreasedstack.size())
//                longestIncreasedSubsequenceArray = strictlyIncreasedstack.size();
//        }
//        return longestIncreasedSubsequenceArray;
        int[] dp = new int[nums.length];
        int ans = 1;
        for(int i=0; i<nums.length; i++){
            int max = 1;
            for(int j=i; j>=0; j--){
                if(nums[j] < nums[i]){
                    max = Math.max(dp[j]+1, max);
                }
            }
            dp[i] = max;
            ans = Math.max(ans, max);
        }
        return ans;
    }
}
