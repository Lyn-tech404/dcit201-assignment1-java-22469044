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
        if(phoneNumber.length() != 10 || !phoneNumber.startsWith("0"))
            { throw new IllegalArgumentException("INVALID PHONE NUMBER ENTERED.");

             }
        if(pin.length() != 4){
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


}