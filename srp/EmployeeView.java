package srp;

public class EmployeeView {

    public void displayInfo(Employee emp) {
        System.out.println("Tên: " + emp.getName() +
                ", Lương cơ bản: " + emp.getBaseSalary());
    }
}