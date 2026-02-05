import java.util.ArrayList;
import java.util.List;

abstract class Employee {
    protected String name;

    public Employee(String name) {
        this.name = name;
    }

    public abstract double calculateSalary();

    public abstract String getInfo();
}

class OfficeEmployee extends Employee {
    private double baseSalary;

    public OfficeEmployee(String name, double baseSalary) {
        super(name);
        this.baseSalary = baseSalary;
    }

    @Override
    public double calculateSalary() {
        return baseSalary;
    }

    @Override
    public String getInfo() {
        return name + " (Office) - Lương: " + String.format("%,.0f", baseSalary);
    }
}

class ProductionEmployee extends Employee {
    private int numOfProducts;
    private double price;

    public ProductionEmployee(String name, int numOfProducts, double price) {
        super(name);
        this.numOfProducts = numOfProducts;
        this.price = price;
    }

    @Override
    public double calculateSalary() {
        return numOfProducts * price;
    }

    @Override
    public String getInfo() {
        return name + " (Production) - Lương: " 
                + String.format("%,.0f", calculateSalary()) 
                + " (" + numOfProducts + " sản phẩm * " + String.format("%,.0f", price) + ")";
    }
}

public class B5 {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();

        employees.add(new OfficeEmployee("Nguyen Van A", 10000000));
        employees.add(new ProductionEmployee("Tran Thi B", 300, 20000));
        employees.add(new ProductionEmployee("Le Van C", 150, 30000));

        double totalSalary = 0;

        System.out.println("Danh sách lương nhân viên:");
        int index = 1;

        for (Employee e : employees) {
            System.out.println(index + ". " + e.getInfo());
            totalSalary += e.calculateSalary();
            index++;
        }

        System.out.println("\n=> TỔNG LƯƠNG CÔNG TY: " + String.format("%,.0f", totalSalary));
    }
}
