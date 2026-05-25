package btvn1;

public class Lecturer extends Staff implements ICapability{
    private int teachingHours;

    public Lecturer(int id, String name, double baseSalary, int teachingHours) {
        super(id, name, baseSalary);
        this.teachingHours = teachingHours;
    }

    @Override
    double calculateTotalSalary() {
        return baseSalary + (teachingHours * 200.000);
    }

    @Override
    public void checkPerformance() {
        System.out.println("Lecturer performance checked.");
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Position: Lecturer");
        System.out.println("Teaching Hours: " + teachingHours);
        System.out.println("Total Salary: " + calculateTotalSalary());
    }
    public void setTeachingHours(int teachingHours) {
        this.teachingHours = teachingHours;
    }
}
