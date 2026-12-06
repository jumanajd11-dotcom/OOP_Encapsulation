public class Account {

    private String id;
    private String name;
    private Integer balance = 0;


    public Account() {

    }

    public Account(String id, String name, Integer balance) {
        this.id = id;
        this.name = name;
        this.balance = balance;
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

    public void setBalance(Integer balance) {
        this.balance = balance;
    }

    public Integer getBalance() {
        return balance;
    }

    public Integer credit(int amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Credited " + amount + " New Balance " + getBalance());
        } else {
            System.out.println("Number must be positive");
        }
        return balance;
    }

    public Integer debit(int amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn " + amount + " New Balance " + getBalance());
        } else {
            System.out.println("Amount exceeded balance");
        }
        return balance;
    }

    public Integer transferTo(Account another, int amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            another.balance += amount;
            System.out.println(getName() + " transferred " + amount + " to " + another.getName());
        } else {
            System.out.println(getName() + " does not have enough balance");        }
        return balance;
    }

    public String toString() {
        return "Account [Id: " + id + ", Name: " + name + ", Balance: " + balance + "]";
    }
}
