package dippy.com.dp.corejava.ComparableAndComparator;

import java.util.Date;

public class State1 {
    private String name;
    private int population;
    private Date estDate;

    public State1(String name, int population, Date estDate) {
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
    public String toString() {
        return "State{" +
                "name='" + name + '\'' +
                ", population=" + population +
                ", estDate=" + estDate +
                '}';
    }
}
