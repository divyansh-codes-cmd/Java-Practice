/*
 * ----------------------------------------------------------------------------
 * TOPIC: ACCESS MODIFIERS IN OOP (THEORY & QUICK REFERENCE)
 * ----------------------------------------------------------------------------
 * 
 * DEFINITION:
 * Access modifiers are keywords that set the visibility/accessibility of classes,
 * variables (fields), and methods. They enforce ENCAPSULATION by acting as 
 * security gates—hiding sensitive data while exposing only necessary actions.
 * 
 * ----------------------------------------------------------------------------
 * 1. VISIBILITY MATRIX (From Most Restrictive -> Most Open)
 * ----------------------------------------------------------------------------
 * Modifier    | Same Class | Same Package | Subclass (Child) | Everywhere
 * ------------|------------|--------------|------------------|------------
 * private     |    YES     |      NO      |        NO        |     NO
 * default*    |    YES     |     YES      |        NO**      |     NO
 * protected   |    YES     |     YES      |       YES        |     NO
 * public      |    YES     |     YES      |       YES        |    YES
 * 
 *  *  'default' means writing NO modifier keyword (package-private in Java).
 *  ** Accessible to a subclass ONLY if the subclass is in the same package.
 * 
 * ----------------------------------------------------------------------------
 * 2. WHEN TO USE EACH MODIFIER
 * ----------------------------------------------------------------------------
 * [private] -> "The Vault"
 *   - Rule: Accessible ONLY inside the exact same class.
 *   - Use for: Sensitive data (balance, PIN, password) & internal helper methods.
 * 
 * [default] -> "The Office Floor"
 *   - Rule: Accessible only to classes inside the same folder/package.
 *   - Use for: Module-level helper classes that shouldn't be exposed outside.
 * 
 * [protected] -> "The Family Recipe"
 *   - Rule: Accessible in the same package + any child class (even in other packages).
 *   - Use for: Base class fields/methods meant to be inherited & customized.
 * 
 * [public] -> "The Storefront"
 *   - Rule: Accessible from anywhere in the entire application.
 *   - Use for: Official APIs, constructors, and safe methods (e.g., withdraw()).
 * 
 * ----------------------------------------------------------------------------
 * 3. WHY IT MATTERS IN REAL-WORLD PROJECTS
 * ----------------------------------------------------------------------------
 * 1. Data Integrity: Blocks invalid states (e.g., prevents setting balance = -500).
 * 2. Loose Coupling: You can rewrite private internal logic without breaking 
 *    other developers' code that relies on your public methods.
 * 3. Clean Autocomplete: Hides clutter so teammates only see usable methods.
 * 
 * GOLDEN RULE (Principle of Least Privilege):
 * Always make everything 'private' first. Only open it up to 'protected' or 
 * 'public' when another class genuinely needs access.
 * ============================================================================
 */


class BankAccount2{
    public String AccountHolderName;
    public String upiId;

    private int atmPin;
    private double balance;

    protected boolean isFlaggedForFraud;

    public BankAccount2(String name, String upiId, int pin, double balance){
        this.AccountHolderName = name;
        this.atmPin = pin;
        this.balance = balance;
        this.upiId = upiId;
        this.isFlaggedForFraud = false;
    }

    public void withdraw(double amount, int enteredPin){
        if(atmPin != enteredPin){
            System.out.println("Transaction Failed: Invalid PIN.");
            return ;
        }
        if (amount <= 0) { 
            System.out.println("Transaction Failed: Invalid amount.");
            return;
        }
        if(amount > this.balance){
            System.out.println("Transaction Failed: Insufficient funds.");
            return ;
        }
        this.balance -= amount;
        System.out.println("Withdrawn " + amount + ". Remaining Balance: ₹" + this.balance);
    }
    protected void addInterest(double rate){
        this.balance += (this.balance * rate / 100); 
    }
    public double getBalance() {
        return this.balance;
    }
}

    class SavingsAccount extends BankAccount2{
        public SavingsAccount(String name, String upiId, double balance, int pin) {
        super(name, upiId, pin, balance);
    }
    public void applyAnnualInterest() {
        if (!isFlaggedForFraud) {
            addInterest(4.0); 
            System.out.println("4% Annual Interest applied to " + AccountHolderName + "'s account.");
        }
    }

}
public class AccessModifiers {
    public static void main(String[] args) {
        SavingsAccount userAccount = new SavingsAccount("Kishan Baranwal", "kishan@okuy", 10000.0, 4321);
        System.out.println("Sending money to: " + userAccount.AccountHolderName + " (" + userAccount.upiId + ")");
        userAccount.withdraw(2000.0, 1111); // Fails due to wrong PIN
        userAccount.withdraw(2000.0, 4321); // Succeeds
        userAccount.applyAnnualInterest();
    }
}


// OUTPUT :- 
// Sending money to: Kishan Baranwal (kishan@okuy)
// Transaction Failed: Invalid PIN.
// Withdrawn 2000.0. Remaining Balance: ?8000.0
// 4% Annual Interest applied to Kishan Baranwal's account.