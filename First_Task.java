package Five;
import java.util.Random;

class Employee {
    private String name;
    private double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getStatus() {
        return String.format("Сотрудник: %s, зарплата: %.2f руб.", name, salary);
    }
}

class HRManager {
    private String name;
    private Random random = new Random();

    public HRManager(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int rollDice() {
        return random.nextInt(6) + 1;
    }

    public void applySalaryChange(Employee employee) {
        int diceResult = rollDice();
        boolean isChanged = false;

        if (diceResult == 3 || diceResult == 6) {
            double newSalary = employee.getSalary() * 0.8;
            employee.setSalary(newSalary);
            isChanged = true;
        }

        System.out.println("HR-менеджер: " + this.name);
        System.out.println("Сотрудник: " + employee.getName());
        System.out.println("Результат броска кубика: " + diceResult);
        System.out.println("Изменение зарплаты: " + (isChanged ? "Да (уменьшена на 20%)" : "Нет"));
        System.out.printf("Итоговая сумма: %.2f руб.\n", employee.getSalary());
        System.out.println("----------------------------------------");
    }
}

public class First_Task {
    public static void main(String[] args) {
        Employee emp1 = new Employee("Алексей", 100000);
        Employee emp2 = new Employee("Мария", 120000);
        Employee emp3 = new Employee("Дмитрий", 85000);

        HRManager hr = new HRManager("Елена");

        hr.applySalaryChange(emp1);
        hr.applySalaryChange(emp2);
        hr.applySalaryChange(emp3);

        System.out.println("=== Итоговое состояние сотрудников ===");
        System.out.println(emp1.getStatus());
        System.out.println(emp2.getStatus());
        System.out.println(emp3.getStatus());
    }
}
