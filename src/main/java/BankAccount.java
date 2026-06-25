import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Random;

public class BankAccount {
    private String nameOwner;
    private int balance;
    private String number;
    private LocalDateTime createdAt;
    private boolean isLocked;

    public BankAccount(String nameOwner) {
        Random rand = new Random();
        this.nameOwner = nameOwner;
        this.balance = 0;
        this.number = String.format("%08d", rand.nextInt(100_000_000));
        this.createdAt = LocalDateTime.now();
        this.isLocked = false;
    }

    public boolean deposit(final int amount) {
        if (amount < 0) {
            return false;
        }
        this.balance += amount;
        return true;
    }

    public boolean withdraw(final int amount) {
        if (amount < 0) {
            return false;
        }
        if (balance < amount) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public boolean transfer(final BankAccount otherAccount, final int amount) {
        if (otherAccount == null) {
            return false;
        }
        if (amount < 0) {
            return false;
        }
        if (balance < amount) {
            return false;
        }
        balance -= amount;
        otherAccount.balance += amount;
        return true;
    }

    @Override
    public String toString() {
        return "BankAccount{" + "nameOwner='" + nameOwner + '\'' + ", balance=" + balance + ", number='" + number + '\'' + ", createdAt=" + createdAt + ", isLocked=" + isLocked + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        BankAccount that = (BankAccount) o;
        return balance == that.balance && isLocked == that.isLocked && Objects.equals(nameOwner, that.nameOwner) && Objects.equals(number, that.number) && Objects.equals(createdAt, that.createdAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nameOwner, balance, number, createdAt, isLocked);
    }
}
