/* ====>>>>>>>  Polymorphism in Java is a core Object-Oriented Programming (OOP) concept meaning "many forms," allowing a  single method or
interface to perform different actions based on the object or parameters involved

Types of Polymorphism in Java:
 * 1. Compile-Time Polymorphism (Static Binding / Method Overloading)
 * 2. Runtime Polymorphism (Dynamic Binding / Method Overriding)

*/

// 1. COMPILE-TIME POLYMORPHISM (Method Overloading)
// ----------------------------------------------------------------------------
// Achieved when multiple methods in the same class have the SAME name 
// but DIFFERENT parameter lists (different number, type, or order of arguments).
// The compiler decides which method to execute before the program runs.

//import java.util.concurrent.Flow.Processor;===

class paymentProcessor{
    // Overloaded method 1: Cash payment
    public void processPayment(double amount){
        System.out.println("Processing Cash payment of $" + amount);
    }

    // Overloaded method 2: Card payment (different number/type of parameters)
    public void processPayment(double amount, String cardNumber){
        System.out.println("Processing Card payment of $" + amount + " using card: " + cardNumber);
    }

    // Overloaded method 3: UPI payment (different parameter count)
    public void processPayment(double amount, String upiId, int pin){
        System.out.println("Processing UPI payment of $" + amount + " via ID: " + upiId);
    }
}


// ----------------------------------------------------------------------------
// 2. RUNTIME POLYMORPHISM (Method Overriding)
// ----------------------------------------------------------------------------
// Achieved when a child class provides a specific implementation of a method 
// already defined in its parent class or interface.
// The JVM decides which method to call at runtime based on the actual object.


class Notification{
    public void send(String message){
        System.out.println("Sending generic notification: " + message);
    }
}
    class EmailNotification extends Notification{
        @Override 
        public void send(String message){
            System.out.println("Sending EMAIL: " + message);
        }
    }
    class SMSNotification extends Notification{
        @Override 
        public void send(String message){
            System.out.println("Sending SMS: " + message);
        }
    }


public class Polymorphism {
    public static void main(String[] args) {
        System.out.println("--- Compile-Time Polymorphism (Overloading) ---");
        paymentProcessor payment = new paymentProcessor();                                                          //NOTE - These are 3 line following the Pollymorphism
        payment.processPayment(50.0);                           // Calls method 1 Cash payment
        payment.processPayment(120.5, "4111-XXXX-XXXX-1234");   // Calls method 2 Card Payment
        payment.processPayment(75.0, "Divyansh@upi", 1234);         // Calls method 3 UPI payment


        System.out.println("\n--- Runtime Polymorphism (Overriding) ---");
        Notification notify;                                            // //NOTE - "These are also three lines following Polymorphism."

        notify = new EmailNotification();
        notify.send("Your order has been shipped!");            // Executes Email version

        notify = new SMSNotification();
        notify.send("Your OTP is 987654");                      // Executes SMS version
    }
}
