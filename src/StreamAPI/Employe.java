package StreamAPI;

import java.util.List;

public class Employe {
    private String name;
    private String address;
    private String email;
    private String phone;
    private Double salary;
    private Integer age;
    private String department;
    private Character gender;
    private List<String> hobbies;



    // ✅ Parameterized Constructor
    public Employe(Integer age, String name, String address, String email, String phone, Double salary,
                   String department, Character gender) {
        this.age = age;
        this.name = name;
        this.address = address;
        this.email = email;
        this.phone = phone;
        this.salary = salary;
        this.department = department;
        this.gender = gender;

    }

    // ✅ Getter and Setter Methods
    public void setAge(Integer age) {
        this.age = age;
    }

    public Integer getAge() {
        return this.age;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPhone() {
        return this.phone;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public Double getSalary() {
        return this.salary;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAddress() {
        return this.address;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDepartment() {
        return this.department;
    }

    public void setGender(Character gender) {
        this.gender = gender;
    }

    public Character getGender() {
        return this.gender;
    }
}
