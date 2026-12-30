package dippy.com.dp.corejava.ComparableAndComparator;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ComparableState {
    public static void main(String[] args) throws ParseException {
        State state1 = new State("California", 39, new SimpleDateFormat("dd-MM-yyyy").parse("02-12-2024"));
        State state2 = new State("California", 39, new SimpleDateFormat("dd-MM-yyyy").parse("11-09-1850"));
        State state3 = new State("Texas", 29, new SimpleDateFormat("dd-MM-yyyy").parse("01-03-1845"));

        List<State> states = new ArrayList<>();
        states.add(state1);
        states.add(state2);
        states.add(state3);

        Collections.sort(states);
        List<State> sortedStates = states.stream().toList();
        System.out.println(sortedStates);
    }
}

