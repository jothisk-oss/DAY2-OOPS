class BankDetails {
    int bankId;
    String bankBranch;
    String bankIFSCCode;

    public BankDetails(int bankId, String bankBranch, String bankIFSCCode) {
        this.bankId = bankId;
        this.bankBranch = bankBranch;
        this.bankIFSCCode = bankIFSCCode;
    }

    void display() {
        System.out.println(this.bankId + " " + this.bankBranch + " " + this.bankIFSCCode);
    }
}

class Employee {
    int empId;
    String empName;
    String designation;
    double basicSalary;

    public Employee(int empId, String empName, String designation, double basicSalary) {
        this.empId = empId;
        this.empName = empName;
        this.designation = designation;
        this.basicSalary = basicSalary;
    }

    double HRA() {
        return basicSalary * 0.20;
    }

    double DA() {
        return basicSalary * 0.10;
    }

    double TA() {
        return basicSalary * 0.05;
    }

    double grossSalary() {
        return basicSalary + HRA() + DA() + TA();
    }

    void displayPayslip() {
        System.out.println("\nBANK PAYSLIP");
        System.out.println("Employee ID       : " + this.empId);
        System.out.println("Employee Name     : " + this.empName);
        System.out.println("Designation       : " + this.designation);
        System.out.println("Basic Salary      : " + this.basicSalary);
        System.out.println("HRA               : " + HRA());
        System.out.println("DA                : " + DA());
        System.out.println("TA                : " + TA());
        System.out.println("Gross Salary      : " + grossSalary());
    }
}

public class BankPayslip {
    public static void main(String[] args) {
        BankDetails bd = new BankDetails(101, "Kadampadi", "IC0032");

        Employee emp = new Employee(
            1001,
            "Jothis",
            "Software Engineer",
            30000d
        );

        bd.display();
        emp.displayPayslip();
    }
}