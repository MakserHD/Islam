public class Vet {

    private String name;
    private String surname;
    private int experience;
    private double salary;

    public Vet() {
        this.name = "John";
        this.surname = "Doe";
        this.experience = 1;
        this.salary = 500.0;
    }

    public Vet(String name, String surname, int experience, double salary) {
        this.name = name;
        this.surname = surname;
        this.experience = experience;
        this.salary = salary;
    }

    public void giveBonus() {
        this.salary = this.salary + 100.0;
        System.out.println("Salary increased! New salary: " + this.salary);
    }

    public void sayHello() {
        System.out.println("Hello, I am Doctor " + this.surname);
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    public int getExperience() { return experience; }
    public void setExperience(int experience) { this.experience = experience; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    @Override
    public String toString() {
        return "Vet: " + name + " " + surname + ", Salary: " + salary;
    }
}