package dippy.com.nd.test;

import java.util.Comparator;
import java.util.Date;

public class Employee{
    private int employeeId; //uniq
    private String name;
    private String title;
    private long salary;
    private Date updated_date;
    //getters and setters are predefined
    //constructor defined


    public Employee() {
    }

    public Employee(int employeeId, String name, String title, long salary, Date updated_date) {
        this.employeeId = employeeId;
        this.name = name;
        this.title = title;
        this.salary = salary;
        this.updated_date = updated_date;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public String getTitle() {
        return title;
    }

    public long getSalary() {
        return salary;
    }

    public Date getUpdated_date() {
        return updated_date;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "employeeId=" + employeeId +
                ", name='" + name + '\'' +
                ", title='" + title + '\'' +
                ", salary=" + salary +
                ", updated_date=" + updated_date +
                '}';
    }
}
