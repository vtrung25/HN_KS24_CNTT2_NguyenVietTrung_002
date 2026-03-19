package ra.presentation;

import ra.business.EmployeeBusiness;
import ra.entity.Employee;

import java.util.Scanner;

public class EmployeeManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeBusiness business = EmployeeBusiness.getInstance();
        while (true) {
            System.out.println("*********** MENU ***********");
            System.out.println("1. Hiển thị danh sách toàn bộ nhân viên");
            System.out.println("2. Thêm mới nhân viên");
            System.out.println("3. Cập nhật thông tin nhân viên theo mã nhân viên");
            System.out.println("4. Xóa nhân viên theo mã nhân viên");
            System.out.println("5. Tìm kiêm nhân viên theo tên");
            System.out.println("6. Lọc danh sách nhân viên xuất sắc");
            System.out.println("7. Sắp xếp nhân viên giảm dần theo lương");
            System.out.println("8. Thoát");

            System.out.print("Nhập lựa chọn của bạn: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    business.displayList();
                    break;
                case 2:
                    while (true) {
                        Employee employee = new Employee();
                        employee.inputData(sc);

                        if (business.addEmployee(employee)) {
                            System.out.print("Tiếp tục thêm mới không? (Yes/No): ");
                            if (!sc.nextLine().equalsIgnoreCase("Yes")){
                                break;
                            }
                        }
                    }
                    break;
                case 3:
                    System.out.print("Nhập ID: ");
                    business.updateEmployee(sc.nextLine(), sc);
                    break;
                case 4:
                    System.out.print("Nhập ID: ");
                    business.deleteEmployee(sc.nextLine());
                    break;
                case 5:
                    System.out.print("Nhập tên: ");
                    business.searchByName(sc.nextLine());
                    break;
                case 6:
                    business.sortBySalaryDesc();
                    break;
                case 7:
                    business.filterbySalary();
                    break;
                case 8:
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ");
            }
        }
    }
}