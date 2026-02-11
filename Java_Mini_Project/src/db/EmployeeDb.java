package db;

import model.entities.Employee;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDb {
    private final List <Employee> employeeList;
    public EmployeeDb(){
        employeeList = new ArrayList<>(){{
            add(new Employee(
                    "Ronaldo",2000.00, LocalDate.now()
            ));
            add(new Employee(
                    "Messi",3000.00, LocalDate.now().minusDays(7)
            ));
            add(new Employee(
                    "Ramos",5000.00, LocalDate.now().minusMonths(2)
            ));
            add(new Employee(
                    "ReachNaldo",5000.00, LocalDate.now()
            ));
            add(new Employee(
                    "Pepe",4500.00, LocalDate.now().minusDays(7)
            ));
            add(new Employee(
                    "Bale",1400.00, LocalDate.now().minusMonths(2)
            ));
            add(new Employee(
                    "Benzema",200.00, LocalDate.now().minusDays(7)
            ));
            add(new Employee(
                    "Gojo Satarou",1400.00, LocalDate.now().minusMonths(2)
            ));
        }};
    }



    public List<Employee> getEmployeeList(){
        return employeeList;
    }
}
