public class Main {
    public static void main(String[] args) {

        System.out.println("-------------------Class 1: Account-------------------");

        Account a1 = new Account("1122003455", "Ahmed", 10000);

        //a1.setId("1122003455");
        //a1.setName("Ahmed");
        //a1.setBalance(10000);

        System.out.println("Your Id is: " + a1.getId());
        System.out.println("Your Name is: " + a1.getName());
        System.out.println("Balance is: " + a1.getBalance());
        System.out.println("Credit : " + a1.credit(5000));
        System.out.println("Debit : " + a1.debit(20000));
        System.out.println(a1.toString());

        System.out.println("------------------------------------------ ");

        Account a2 = new Account("1100223455", "Omar", 20000);

        //a2.setId("1100223455");
        //a2.setName("Omar");
        //a2.setBalance(20000);

        System.out.println("Your Id is: " + a2.getId());
        System.out.println("Your Name is: " + a2.getName());
        System.out.println("Balance is: " + a2.getBalance());
        System.out.println("Credit : " + a2.credit(-500));
        System.out.println("Debit : " + a2.debit(1000));
        System.out.println(a2.getName() + " balance after transfer: " + a2.transferTo(a1, 50000));
        System.out.println(a2.toString());

        System.out.println("------------------------------------------ ");

        Account a3 = new Account("100123455", "Noor", 0);

        //a3.setId("100123455");
        //a3.setName("Noor");
        //a3.setBalance(0);

        System.out.println("Your Id is: " + a3.getId());
        System.out.println("Your Name is: " + a3.getName());
        System.out.println("Balance is: " + a3.getBalance());
        System.out.println(a1.getName() + " balance after transfer: " + a1.transferTo(a3, 2000));
        System.out.println(a3.getName() + " balance after transfer: " + a3.getBalance());
        System.out.println(a1.toString());
        System.out.println(a3.toString());

        System.out.println("------------------------------------------ ");

        System.out.println("-------------------Class 2: Employee-------------------");

        Employee e1 = new Employee("11943705", "Jood", 10000);

        //e1.setId("11943705");
        //e1.setName("Jood");
        //e1.setSalary(10000);

        System.out.println("Your Id is: " + e1.getId());
        System.out.println("Your Name is: " + e1.getName());
        System.out.println("Your Salary is: " + e1.getSalary());
        System.out.println("Annual Salary is: " + e1.getAnnualSalary());
        System.out.println("Raised Salary is: " + e1.raisedSalary(10));
        System.out.println(e1.toString());

        System.out.println("------------------------------------------ ");

        Employee e2 = new Employee("11705943", "Jana", 20000);

        //e2.setId("11705943");
        //e2.setName("Jana");
        //e2.setSalary(20000);

        System.out.println("Your Id is: " + e2.getId());
        System.out.println("Your Name is: " + e2.getName());
        System.out.println("Your Salary is: " + e2.getSalary());
        System.out.println("Annual Salary is: " + e2.getAnnualSalary());
        System.out.println("Raised Salary is: " + e2.raisedSalary(-20));
        System.out.println(e2.toString());

        System.out.println("------------------------------------------ ");

        Employee e3 = new Employee("110094357", "Amjad", 30000);

        //e3.setId("110094357");
        //e3.setName("Amjad");
        //e3.setSalary(30000);

        System.out.println("Your Id is: " + e3.getId());
        System.out.println("Your Name is: " + e3.getName());
        System.out.println("Your Salary is: " + e3.getSalary());
        System.out.println("Annual Salary is: " + e3.getAnnualSalary());
        System.out.println("Raised Salary is: " + e3.raisedSalary(5));
        System.out.println(e3.toString());

        System.out.println("------------------------------------------ ");
    }
}
