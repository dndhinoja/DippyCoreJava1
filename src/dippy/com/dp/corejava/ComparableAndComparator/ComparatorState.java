package dippy.com.dp.corejava.ComparableAndComparator;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ComparatorState {
    public static void main(String[] args) throws ParseException {
        State1 state1 = new State1("California", 39, new SimpleDateFormat("dd-MM-yyyy").parse("02-12-2024"));
        State1 state2 = new State1("California", 39, new SimpleDateFormat("dd-MM-yyyy").parse("11-09-1850"));
        State1 state3 = new State1("Texas", 29, new SimpleDateFormat("dd-MM-yyyy").parse("01-03-1845"));

        List<State1> states = new ArrayList<>();
        states.add(state1);
        states.add(state2);
        states.add(state3);

        Collections.sort(states, new ComparatorClass());
        List<State1> sortedStates = states.stream().toList();
        System.out.println(sortedStates);
    }
}

class ComparatorClass implements Comparator<State1> {
    @Override
    public int compare(State1 o1, State1 o2) {
        int compValue = o1.getName().compareTo(o2.getName());
        if (compValue == 0) {
            if(Integer.compare(o1.getPopulation(), o2.getPopulation())==0)
                return o1.getEstDate().compareTo(o2.getEstDate());
        }
        return compValue;
    }


}
