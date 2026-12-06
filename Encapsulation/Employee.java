public class Employee {

    private String id;
    private String name;
    private Integer salary;

    public Employee() {

    }

    public Employee(String id, String name, Integer salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;

    }

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setSalary(Integer salary) {
        this.salary = salary;
    }

    public Integer getSalary() {
        return salary;
    }

    public Integer getAnnualSalary() {
        return salary * 12;
    }

    public Integer raisedSalary(int percent) {
        if (percent > 0) {
            salary += salary * percent / 100;
            System.out.println("Salary raised by " + percent + "% New Salary " + getSalary());
        } else {
            System.out.println("Percent must be positive");
        }
        return salary;
    }

    public String toString() {
        return "Employee [Id: " + id + ", Name: " + name + ", Salary: " + salary + "]";
    }
}
