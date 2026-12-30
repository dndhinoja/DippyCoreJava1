package dippy.com.dp.corejava.datastructure;

import java.util.List;

public class ListInterface {
    public static void main(String[] args) {
        List<Integer> list = List.of(1, 2, 3, 4, 5);
        int value = list.get(1);
        System.out.println(value);
    }
}
