package dippy.com.dp.corejava.datastructure;

import java.util.*;

public class IteratorEnumeration {
    public static void main(String[] args) {

        Vector<Integer> vector = new Vector<>();
        vector.add(1);
        vector.add(2);

        Enumeration<Integer> enumeration = vector.elements();
        while (enumeration.hasMoreElements()){
            Integer s = enumeration.nextElement();
            //remove method is not exist for enumeration
            System.out.println(s);
        }

        Vector<String> v = new Vector<>();
        v.add("Dippy"); v.add("Nirav");

        Enumeration e = v.elements();
        while (e.hasMoreElements()){
            String s = (String) e.nextElement();
            //if(s.equals("Nirav")){
                System.out.println(s);
            //}
        }

        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        System.out.println(list);
        Iterator iterator = list.iterator();
        while (iterator.hasNext()){
            Integer s = (Integer) iterator.next();
            if(s==1){
                iterator.remove();
                System.out.println(s);
            }
        }
        System.out.println(list);
    }
}
