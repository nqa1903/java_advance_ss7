package srp;

public class Main {

    public static void main(String[] args) {

        Employee emp = new Employee("Nguyễn Văn A", 10000000);

        SalaryCalculator calculator = new SalaryCalculator();
        double salary = calculator.calculateSalary(emp);

        System.out.println("Lương: " + salary);

        EmployeeRepository repo = new EmployeeRepository();
        repo.saveToFile(emp);

        EmployeeView view = new EmployeeView();
        view.displayInfo(emp);
    }
}