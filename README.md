a. NAME: Aillyn Obeng Ansong
Student ID: 22469044
b. link to repository: https://github.com/Lyn-tech404/dcit201-assignment1-java-22469044.git
c. 1.How q1 was run:Open a terminal in the root repository folder and run:
```bash
cd q1-encapsulation
javac *.java
java WalletTest

    2. How q2 was run: cd q2-inheritance
javac *.java
java VehicleTest

   3. How q3 was run: cd q3-polymorphism
javac *.java
java PayrollTest

4. How q4 was run : cd q4-abstraction
javac *.java
java NotificationTest


d. 1. output of q1:--- Initial Wallets ---
Ama Mensah (024****567): GHS 1000.00
Kwame Boateng (055****543): GHS 500.00

--- Deposits ---
Valid deposit (+500): true
Invalid deposit (-50): false

--- Withdrawals ---
Wrong PIN withdrawal: false
Valid withdrawal (200): true

--- Transfer ---
Ama transfers 300 to Kwame: true

--- Balance & Limit Checks ---
Over-balance withdrawal (5000): false
Over daily limit withdrawal (4800): false

--- PIN Change ---
Change PIN (1234 -> 5678): true
Withdraw with old PIN: false
Withdraw with new PIN: true

--- Invalid Phone Test ---
Caught invalid phone number: INVALID PHONE NUMBER ENTERED.

--- Final Wallets ---
Ama Mensah (024****567): GHS 5950.00
Kwame Boateng (055****543): GHS 800.00
PS C:\Users\obeng\OneDrive\Desktop\DCIT-201-ASSIGNMENT 1-Java\dcit201-assignment1-java-22469044\q1-encapsulation> 

2. output of q2: Reg: GR-1234-24 | Capacity: 15 | Route: Tema - Circle
Fare for 20 km: GHS 21.00

Reg: GW-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

Reg: GT-9012-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 55.00

Reg: GE-3456-25 | Capacity: 32 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 105.00


    Compiler error after trying to override getRegistrationNumber() in Taxi:
    Taxi.java:29: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error

   3. output of q3: --- Staff List ---
STF-001 - Ama Mensah (Salaried): GHS 4500.00
STF-002 - Kwame Boateng (Hourly): GHS 4562.50
STF-003 - Efua Owusu (Commission): GHS 3500.00
STF-004 - Kofi Asante (Intern): GHS 1200.00

Total Payroll: GHS 13762.50

--- Bonus Calculations (for Ama Mensah) ---
Default Bonus (10%): GHS 450.00
Custom Bonus (15%): GHS 675.00

--- Employee Descriptions ---
Ama Mensah is on a fixed amount.
Kwame Boateng worked 175.0 hours.
Efua Owusu made GHS 15000.00 in sales.
Kofi Asante is on a fixed amount.

  4. Output of q4: --- Sending All Notifications ---
[SMS] Sent to 0241234567: "DCIT 201 class tomorrow at 8:0..." (Cost: GHS 0.05)
[SMS] Sent to 0559876543: "Attention all Level 200 Comput..." (Cost: GHS 0.10)
[Email] Sent to ama.mensah@st.ug.edu.gh: "Your mid-semester grades have ..." (Cost: GHS 0.00)
[Push] Sent to tok_98a76b54c321: "New lecture slides uploaded to..." (Cost: GHS 0.00)
[Email] FAILED: Invalid recipient (kwame@ugeduh)

Total Cost of Valid Notifications: GHS 0.15

--- Scheduling Valid Schedulable Notifications ---
[SMS] Scheduled for 0241234567 at 2026-12-30 09:00 AM
[SMS] Scheduled for 0559876543 at 2026-12-30 09:00 AM
[Email] Scheduled for ama.mensah@st.ug.edu.gh at 2026-12-30 09:00 AM
PS C:\Users\obeng\OneDrive\Desktop\DCIT-201-ASSIGNMENT 1-Java\dcit201-assignment1-java-22469044\q4-Abstraction (Student

  Compiler error after trying new Notification(...) in main, paste the compiler error: NotificationTest.java:4: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error



e. 1. Answer to q1:• No setBalance(): A wallet's balance must only change through controlled methods (deposit(), withdraw(), and transfer()). Providing setBalance() would allow external code to overwrite the balance arbitrarily without verifying the PIN, checking the daily limit, preventing negative values, or updating transactionCount and withdrawnToday.
• No getPin(): The PIN is private security data used internally to authorize transactions and PIN changes. Exposing getPin() would leak sensitive user credentials to outside classes.
• If balance were public: Any outside code could directly assign invalid values (such as wallet.balance = -200 or wallet.balance = 50000), completely bypassing PIN authentication, daily withdrawal limits, and transaction tracking, leaving the wallet in an inconsistent state.

    2. Answer to q2:
        class hierarchy 
        Vehicle
+-- Trotro
+-- Taxi
+-- IntercityBus
    +-- VipBus
• Why the error occurs: In Vehicle.java, getRegistrationNumber() is declared with the final keyword (public final String getRegistrationNumber()). In Java, marking a method final locks its implementation so that no subclass (Taxi, Trotro, IntercityBus, or VipBus) can override or change its behavior.
• Design purpose: A vehicle's registration number is a permanent, unique identifier that must always be returned consistently across all vehicle types without alteration by subclasses

    3. Answer to q3:• Compile-time polymorphism (static binding): Shown by the two overloaded calculateBonus methods in Payroll (calculateBonus(Employee e) and calculateBonus(Employee e, double percent)). Both methods share the exact same name, and the Java compiler decides which version to call at compile time based on the number and types of arguments passed.
• Run-time polymorphism (dynamic dispatch): Shown by the overridden calculatePay() and getRole() methods across Employee, HourlyEmployee, CommissionEmployee, and Intern, as well as toString() calling getRole() and calculatePay() when looping over Employee[] in Payroll.totalPayroll() and PayrollTest.
• Why each employee prints the correct role even though the array type is Employee[]: An Employee[] array stores references typed as Employee, but each slot holds a concrete subclass object (HourlyEmployee, CommissionEmployee, Intern, or Employee) in memory. When System.out.println(e) invokes Employee.toString(), Java uses dynamic method dispatch at runtime to look up the actual object's class in memory and execute that specific subclass's overridden getRole() and calculatePay() methods rather than the parent Employee versions.

   4. Answer to q4: • Why new Notification(...) fails: Notification is declared abstract because it is an incomplete blueprint—it defines shared fields (recipient, message) and the send() template method, but leaves getChannel(), isValidRecipient(), and getCost() without implementations. Java forbids creating direct instances (new Notification(...)) of an abstract class because it would not know how to run those unimplemented abstract methods.
• Why Notification is an abstract class while Schedulable is an interface:
	• Notification represents an "is-a" relationship where all notification types share common state (private final recipient and message fields), a constructor, getters, and concrete shared logic (public final String send()).
	• Schedulable represents a "can-do" capability (schedule(String dateTime)) with no shared state or fields that applies only to some notification types (SmsNotification and EmailNotification), while allowing PushNotification to opt out cleanly.



f. I used AI to help me understand some code syntaxes that were new to me and why I was getting some errors.


