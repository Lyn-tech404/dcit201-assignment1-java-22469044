//ID: 22469044, q1
public class MoMoWallet{
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.00;
    public MoMoWallet(String ownerName, String phoneNumber, String pin)
    {
        if(phoneNumber.matches("\\d{10}") || !phoneNumber.startsWith("0"))
            { throw new IllegalArgumentException("INVALID PHONE NUMBER ENTERED.");

             }
        if(!pin.matches("\\d{4}")){
            throw new IllegalArgumentException("4 Digit PIN required");
        }
           
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.00;
    }
    public boolean deposit(double amount){
        if(amount <= 0){
          return false ;
        }
        else{
            balance += amount;
            transactionCount++;
       return true;
        }
        
    }
    public boolean withdraw(double amount, String enteredpin){
    if(!enteredpin.equals(pin) || amount <= 0 || amount > balance || (withdrawnToday + amount) > DAILY_LIMIT){
       return false;
    }  
    else{
        balance -= amount;
        transactionCount++;
        withdrawnToday += amount;
        return true;
    }
    }
    public boolean transfer(MoMoWallet to, double amount, String pin){
     if(to == null || to == this){
        return false;
     }
    if(!this.withdraw(amount, pin)){
        return false;
    }
    else{
        to.deposit(amount);
        return true;
    }
    }
    public boolean changePin(String oldPin, String newPin){
        if( oldPin == null || newPin == null || !oldPin.equals(pin) || !newPin.matches("\\d{4}")){
            return false;
        }
        else{
            this.pin = newPin;
            return true;
        }
    }
    public String getOwnerName(){
        return this.ownerName;
    }
    public String getPhoneNumber(){
        return this.phoneNumber;
    }
    public double getBalance(){
        return this.balance;
    }
    public int getTransactionCount(){
        return this.transactionCount;
    }
    public String getMaskedPhone(){
        if(phoneNumber == null || !phoneNumber.matches("\\d{10}") || phoneNumber.charAt(0) != 0){
            return "INVALID PHONE NUMBER";
        }
        String firstThree = phoneNumber.substring(0, 3);
    String lastThree = phoneNumber.substring(7);
    return firstThree + "****" + lastThree;
}

@Override
public String toString() {
    return String.format("%s (%S): GHS %.2f", this.ownerName, getMaskedPhone(), this.balance);
}
    }
