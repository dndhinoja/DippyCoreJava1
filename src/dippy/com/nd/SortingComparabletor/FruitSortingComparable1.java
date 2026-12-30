package dippy.com.nd.SortingComparabletor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FruitSortingComparable1 {
    public static void main(String[] args){
        FruitComparable fruitComparable = new FruitComparable(55, "dipali", "zz");
        FruitComparable fruitComparable1 = new FruitComparable(11, "dhinoja", "bb");

        List<FruitComparable> list = new ArrayList<>();
        list.add(fruitComparable);
        list.add(fruitComparable1);
        System.out.println(list.get(0).getFruitName()+"Before");
        Collections.sort(list);
        System.out.println(list.get(0).getFruitName().toString());
    }
}
