package dippy.com.dp.corejava.ComparableAndComparator;

import java.util.Date;

public class State implements Comparable<State> {
    private String name;
    private int population;
    private Date estDate;

    public State(String name, int population, Date estDate) {
        this.name = name;
        this.population = population;
        this.estDate = estDate;
    }

    public String getName() {
        return name;
    }

    public int getPopulation() {
        return population;
    }

    public Date getEstDate() {
        return estDate;
    }

    @Override
    public int compareTo(State o) {
        int compValue = this.name.compareTo(o.name);
        if (compValue == 0) {
            if(Integer.compare(this.population, o.population)==0)
                return this.estDate.compareTo(o.estDate);
        }
        return compValue;
    }

    @Override
    public String toString() {
        return "State{" +
                "name='" + name + '\'' +
                ", population=" + population +
                ", estDate=" + estDate +
                '}';
    }
}
