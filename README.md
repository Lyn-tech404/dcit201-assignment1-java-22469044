a. NAME: Aillyn Obeng Ansong
Student ID: 22469044
b. link to repository: https://github.com/Lyn-tech404/dcit201-assignment1-java-22469044.git
c. 1.How q1 was run:Open a terminal in the root repository folder and run:
```bash
cd q1-encapsulation
javac *.java
java WalletTest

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

e. 1. Answer to q1:• No setBalance(): A wallet's balance must only change through controlled methods (deposit(), withdraw(), and transfer()). Providing setBalance() would allow external code to overwrite the balance arbitrarily without verifying the PIN, checking the daily limit, preventing negative values, or updating transactionCount and withdrawnToday.
• No getPin(): The PIN is private security data used internally to authorize transactions and PIN changes. Exposing getPin() would leak sensitive user credentials to outside classes.
• If balance were public: Any outside code could directly assign invalid values (such as wallet.balance = -200 or wallet.balance = 50000), completely bypassing PIN authentication, daily withdrawal limits, and transaction tracking, leaving the wallet in an inconsistent state.

f. I used AI to help me understand some code syntaxes that were new to me and why I was getting some errors.


