package srp;

public class EmployeeRepository {

    public void saveToFile(Employee emp) {
        System.out.println("Đã lưu nhân viên " + emp.getName() + " vào file.");
    }
}