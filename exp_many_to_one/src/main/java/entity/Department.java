package entity;

import jakarta.persistence.*;
import jdk.jfr.Enabled;

import java.util.List;

@Entity
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  int department_id;
    private String name;
    @OneToMany(mappedBy = "department_id",cascade = {CascadeType.PERSIST,CascadeType.MERGE})
    private List<Employee> employee_id;

    public Department() {
    }

    public Department( String name, List<Employee> employee_id) {

        this.name = name;
        this.employee_id = employee_id;
    }

    public int getDepartment_id() {
        return department_id;
    }

    public void setDepartment_id(int department_id) {
        this.department_id = department_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Employee> getEmployee_id() {
        return employee_id;
    }

    public void setEmployee_id(List<Employee> employee_id) {
        this.employee_id = employee_id;
    }
}
