/*
 * =====================================================================
 * WHAT IS THE 'static' KEYWORD IN JAVA?
 * =====================================================================
 * 1. Meaning: 'static' means SHARED BY EVERYONE. It belongs to the 
 *    whole Class, not to any single Object.
 * 
 * 2. Static Variable: Only ONE copy is created in memory. If one 
 *    person changes it, it changes for everyone.
 *    (Real-life example: One Wi-Fi password shared by a whole family).
 * 
 * 3. Static Method: Can be called directly using the Class name 
 *    WITHOUT creating an object first.
 * 
 * 4. Why use it? It saves computer memory and makes shared tools 
 *    easy to access.
 * =====================================================================
 */

class FamilyMember{
    String name;
    static String wifiPassword = "JIO@897656";
    
    FamilyMember(String name){
        this.name = name;
    }
    // Non-static method: Shows one person's details
    void ShowsDetails() {
        System.out.println(name + " uses Wi-Fi password: " + wifiPassword);
    }
    static void changeWifiPassword(String newPassword){
        wifiPassword = newPassword;
        System.out.println("-> Wi-Fi password updated for everyone!");
    } 
}
public class Static {
    public static void main(String[] args) {
        FamilyMember member1 = new FamilyMember("Anamika");
        FamilyMember member2 = new FamilyMember("Divyansh");
        
        member1.ShowsDetails();
        member2.ShowsDetails();

        FamilyMember.changeWifiPassword("AnJIO@78678");
        member1.ShowsDetails();
        member2.ShowsDetails();
    }
}
