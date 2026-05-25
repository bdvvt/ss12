package btvn1;

public class AdminStaff extends Staff implements ICapability {
    private double bonus;

    public AdminStaff(int id, String name, double baseSalary, double bonus) {
        super(id, name, baseSalary);
        this.bonus = bonus;
    }

    @Override
    double calculateTotalSalary() {
        return baseSalary + bonus;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Position: Admin Staff");
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + calculateTotalSalary());
    }

    @Override
    public void checkPerformance() {
        System.out.println("Admin staff performance checked.");
    }
    public void setBonus(double bonus) {
        this.bonus = bonus;
    }
}
