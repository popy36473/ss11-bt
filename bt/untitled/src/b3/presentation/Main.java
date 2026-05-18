package b3.presentation;

import b3.model.BonusEligible;
import b3.model.Employee;
import b3.model.FullTimeEmployee;
import b3.model.PartTimeEmployee;

public class Main {
    public static void main(String[] args) {
        Employee[] employees = new Employee[3];

        employees[0] = new FullTimeEmployee(1, "Nguyễn Văn A", 10000000);
        employees[1] = new PartTimeEmployee(2, "Trần Thị B", 80, 50000);
        employees[2] = new FullTimeEmployee(3, "Lê Văn C", 12000000);

        for (Employee employee : employees) {
            employee.showInfo();

            System.out.println("Lương: " + employee.calculateSalary());

            if (employee instanceof BonusEligible) {
                BonusEligible bonusEmployee = (BonusEligible) employee;
                System.out.println("Thưởng: " + bonusEmployee.calculateBonus());
            } else {
                System.out.println("Không có thưởng");
            }

            System.out.println("--------------------");
        }
    }
}