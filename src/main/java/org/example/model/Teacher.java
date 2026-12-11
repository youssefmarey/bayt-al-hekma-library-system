package org.example.model;

public class Teacher extends Member{
    private String department;

    public Teacher(int id, String name, String department){
        super(id , name , "Teacher" , 5);
        setDepartment(department);
    }

    private void setDepartment(String department) {
        if (department == null || department.isBlank()) {
            throw new IllegalArgumentException("Department is empty");
        }
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String getExtraDetail() {
        return "Department: " + getDepartment();
    }
}
