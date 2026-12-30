package dippy.com.nd.abc.test;

import java.util.*;

public class EmployeeUtil{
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
    }
    public void filterEmployees(List<Employee> employeelist){

        HashMap<Integer, Employee> hashMap = new HashMap<>();
        for(Employee employee:employeelist){
            int id = employee.getEmployeeId();

            if(hashMap.containsKey(id)){
                if(hashMap.get(id).getUpdated_date().before(employee.getUpdated_date())){
                    hashMap.put(id, employee);
                    continue;
                }
                continue;
            }
            hashMap.put(employee.getEmployeeId(), employee);
        }
        // todo - filter the input and find all unique employees,
        //if we encounter a duplicate, comparision should be done on updated_date and get more recent one
        for(int i =0; i<hashMap.size(); i++){
            System.out.println(hashMap.entrySet());
        }
    }
}
