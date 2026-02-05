public class BTTH {
    public static void main(String[] args) {
        Employee e1 = new Manager("Anh", 1000, 500);
        Employee e2 = new Developer("Binh", 1000, 20);

        System.out.println(e1.getName() + ": " + e1.getSalary());
        System.out.println(e2.getName() + ": " + e2.getSalary());

        Manager m = new Manager("Cuong", 1200, 300);
        System.out.println(m.getSalary(200));
    }
}

class Employee {
    protected String name;
    protected double baseSalary;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public String getName() {
        return name;
    }

    double getSalary() {
        return baseSalary;
    }
}

class Manager extends Employee {
    private double bonus;

    public Manager(String name, double baseSalary, double bonus) {
        super(name, baseSalary);
        this.bonus = bonus;
    }

    @Override
    double getSalary() {
        return super.getSalary() + bonus;
    }

    double getSalary(int extraBonus) {
        return getSalary() + extraBonus;
    }
}

class Developer extends Employee {
    private int overtimeHours;

    public Developer(String name, double baseSalary, int overtimeHours) {
        super(name, baseSalary);
        this.overtimeHours = overtimeHours;
    }

    @Override
    double getSalary() {
        return super.getSalary() + overtimeHours * 50;
    }
}
