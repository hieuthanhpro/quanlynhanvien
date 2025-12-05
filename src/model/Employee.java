package model;

public class Employee {
    private String id;
    private String name;
    private double baseSalary;
    private String branch;

    public Employee(String id, String name, String branch, double baseSalary) {
        this.id = id;
        this.name = name;
        this.branch = branch;
        this.baseSalary = baseSalary;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getBranch() { return branch; }
    public double getBaseSalary() { return baseSalary; }

    public void setId(String id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setBranch(String branch) { this.branch = branch; }
    public void setBaseSalary(double baseSalary) { this.baseSalary = baseSalary; }
}
