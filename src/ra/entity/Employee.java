package ra.entity;

import java.util.Scanner;

public class Employee {
    private String empID;
    private String empName;
    private int age;
    private double salary;

    public Employee(){};

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getEmpID() {
        return empID;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public void setEmpID(String empID) {
        this.empID = empID;
    }

    public Employee(String empID, String empName, int age, double salary){
        this.empID = empID;
        this.empName = empName;
        this.age = age;
        this.salary = salary;
    }

    public void inputData(Scanner scanner){
        System.out.print("Nhập vào mã nhân viên: ");
        this.empID = scanner.nextLine();
        System.out.print("Nhập vào tên nhân viên: ");
        this.empName = scanner.nextLine();
        while (true){
            System.out.print("Nhập vào tuổi nhân viên (từ 18 tuổi trở lên): ");
            this.age = Integer.parseInt(scanner.nextLine());
            if(age>=18){
                break;
            }
            System.out.println("Nhập sai tuổi nhân viên");
        }
        while (true){
            System.out.print("Nhập vào lương nhân viên (lương phải lớn hơn 0): ");
            this.salary = Double.parseDouble(scanner.nextLine());
            if(salary>0){
                break;
            }
            System.out.println("Nhập sai lương nhân viên");
        }
    }

    public void displayData() {
        System.out.printf("%-6s | %-15s | %-3d | %-4.1f\n",
                empID, empName, age, salary);
    }

}
