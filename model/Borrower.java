package model;

/** INHERITANCE: Borrower extends Person. */
public class Borrower extends Person {
    private String borrowerNo;
    private String type;        // STUDENT, TEACHER, STAFF
    private String department;

    public String getBorrowerNo() { return borrowerNo; }
    public void setBorrowerNo(String borrowerNo) { this.borrowerNo = borrowerNo; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    @Override public String getTypeLabel() { return type; }   // POLYMORPHISM (override)
    @Override public String toString() { return borrowerNo + " - " + getFullName(); }
}
