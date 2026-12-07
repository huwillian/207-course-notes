/** Class and interface declarations for the Chapter 3 account diagram. */
abstract class Account {
    protected double balance;

    public Account(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        throw new UnsupportedOperationException("Method body omitted for the UML exercise");
    }

    public abstract boolean withdraw(double amount);
}

interface InterestBearing {
    void addInterest();
}

class ChequingAccount extends Account {
    private double overdraftLimit;

    public ChequingAccount(double balance) {
        super(balance);
    }

    @Override
    public boolean withdraw(double amount) {
        throw new UnsupportedOperationException("Method body omitted for the UML exercise");
    }
}

class SavingsAccount extends Account implements InterestBearing {
    private double rate;

    public SavingsAccount(double balance) {
        super(balance);
    }

    @Override
    public boolean withdraw(double amount) {
        throw new UnsupportedOperationException("Method body omitted for the UML exercise");
    }

    @Override
    public void addInterest() {
        throw new UnsupportedOperationException("Method body omitted for the UML exercise");
    }
}
