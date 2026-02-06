package Test;

import DAO.DepartmentDAO;
import entity.Department;
import entity.Employee;

import java.util.ArrayList;
import java.util.List;

public class test {
    public static void main(String[] args) {

        Department department = new Department();
        department.setName("B9D55");

        List<Employee> employees = new ArrayList<>();

        // tạo 30 employee
        for (int i = 1; i <= 30; i++) {
            Employee employee = new Employee();
            employee.setName("Phùng Văn Thu " + i);

            // gán quan hệ MANY -> ONE
            employee.setDepartment_id(department);

            employees.add(employee);
        }

        // gán ONE -> MANY
        department.setEmployee_id(employees);

        DepartmentDAO departmentDAO = new DepartmentDAO();
        departmentDAO.create(department);
    }
}
