package dippy.com.dp.corejava.java8.practice;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Single_Number_II {
    public static void main(String[] args) {
        Single_Number_II single_number_ii = new Single_Number_II();
        int[] a = {2,2,3,2};
        single_number_ii.singleNumber(a);
    }
    public int singleNumber(int[] nums) {
//        Map<Integer, Integer> countForNumber = new HashMap<>();
//        for(int i =0; i<nums.length; i++){
//            if(!countForNumber.containsKey(nums[i]))
//                countForNumber.put(nums[i], 0);
//            countForNumber.put(nums[i], countForNumber.get(nums[i]+1));
//        }
        Optional<Integer> a = Arrays.stream(nums)
                .mapToObj(num -> Integer.valueOf(num))
                .collect(Collectors.groupingBy(Function.identity(), HashMap::new, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(i -> i.getValue()==1)
                .map(i -> i.getKey())
                .findFirst();

        System.out.println(a);
        return a.orElse(0);
    }
}
