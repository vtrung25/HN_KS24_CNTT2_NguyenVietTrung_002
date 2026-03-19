package ra.business;

import ra.entity.Employee;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

public class EmployeeBusiness {
    private static EmployeeBusiness instance;
    private List<Employee> employeesList;

    private EmployeeBusiness() {
        employeesList = new ArrayList<>();
    }
    public static EmployeeBusiness getInstance() {
        if (instance == null) {
            instance = new EmployeeBusiness();
        }
        return instance;
    }

    public void displayList() {
        if (employeesList.isEmpty()) {
            System.out.println("Danh sách rỗng");
            return;
        }
        employeesList.forEach(Employee::displayData);
    }

    public boolean addEmployee(Employee employee) {
        boolean exists = employeesList.stream()
                .anyMatch(e -> e.getEmpID().equals(employee.getEmpID()));

        if (exists) {
            System.out.println("Mã nhân viên đã tồn tại");
            return false;
        }
        employeesList.add(employee);
        return true;
    }

    public Optional<Employee> findById(String id) {
        return employeesList.stream()
                .filter(e -> e.getEmpID().equals(id))
                .findFirst();
    }

    public void updateEmployee(String id, Scanner sc) {
        Optional<Employee> opt = findById(id);

        if (!opt.isPresent()) {
            System.out.println("Mã nhân viên không tồn tại trong hệ thống");
            return;
        }

        Employee employee = opt.get();

        System.out.println("1. Tên\n2. Tuổi\n3. Lương");
        int choice = Integer.parseInt(sc.nextLine());


        switch (choice) {
            case 1:
                System.out.print("Nhập tên mới: ");
                employee.setEmpName(sc.nextLine());
                break;
            case 2:
                System.out.print("Nhập tuổi mới: ");
                employee.setAge(Integer.parseInt(sc.nextLine()));
                break;
            case 3:
                System.out.print("Nhập lương mới: ");
                employee.setSalary(Double.parseDouble(sc.nextLine()));
                break;
        }
    }

    public void deleteEmployee(String id) {
        int sizeBefore = employeesList.size();

        employeesList.removeIf(e -> e.getEmpID().equals(id));

        if (sizeBefore == employeesList.size()) {
            System.out.println("Mã nhân viên không tồn tại trong hệ thống");
        }
    }

    public void searchByName(String name) {
        List<Employee> result = employeesList.stream()
                .filter(e -> e.getEmpName().toLowerCase()
                        .contains(name.toLowerCase()))
                .collect(Collectors.toList());

        if (result.isEmpty()) {
            System.out.println("Không tìm thấy");
        } else {
            result.forEach(Employee::displayData);
            System.out.println("Tổng: " + result.size());
        }
    }

    public void filterbySalary() {
        employeesList.stream()
                .filter(e -> e.getSalary()>=15000000)
                    .forEach(Employee::displayData);
    }

    public void sortBySalaryDesc() {
        employeesList = employeesList.stream()
                .sorted((a, b) -> Double.compare(b.getSalary(), a.getSalary()))
                .collect(Collectors.toList());

        displayList();
    }
    }
