
package org.example.employeeservice.model;

public class EmployeeEvent {

    private int employeeId;
    private String employeeName;
    private String department;

    public EmployeeEvent() {
    }

    public EmployeeEvent(int employeeId,
                         String employeeName,
                         String department) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
