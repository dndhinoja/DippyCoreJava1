package dippy.com.nd.test;

import java.util.*;

public class EmployeeUtil{
    public Collection<Employee> filterEmployees(List<Employee> employeelist){
        // todo - filter the input and find all unique employees,
        //if we encounter a duplicate, comparision should be done on updated_date and get more recent one
        employeelist.sort(new SortingHelper());
        Collections.sort(employeelist, new SortingHelper());
        return employeelist;
    }

    public static void main(String[] args) {
        EmployeeUtil employeeUtil = new EmployeeUtil();

        List<Employee> list = new ArrayList<>();
        Employee employee1 = new Employee(5, "name1","S/w eng", 100000,new Date("04/10/2023"));
        Employee employee2 = new Employee(6, "name1","S/w eng", 100000,new Date("04/10/2023"));
        Employee employee3 = new Employee(5, "name1","Sr S/w eng", 140000,new Date("04/13/2023"));
        list.add(employee1);
        list.add(employee2);
        list.add(employee3);
        employeeUtil.filterEmployees(list);
        System.out.println(list);
    }

    class SortingHelper implements Comparator<Employee>{

        @Override
        public int compare(Employee o1, Employee o2) {
            return o1.getEmployeeId()-o2.getEmployeeId();
            //return o1.getUpdated_date().compareTo(o1.getUpdated_date());
        }
    }



}
