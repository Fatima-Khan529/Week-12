class InsufficientFundsException extends Exception{
    InsufficientFundsException(String message){
    super(message);}
}
class BankAccount{
double balance;
BankAccount(double balance){
this.balance=balance;
}
void withdrawl(double amount) throws InsufficientFundsException{
    if(amount>balance){
throw new InsufficientFundsException("Not enough balance,you balance is"+balance);}
    else{
    balance -= amount;
        System.out.println("Withdrawn ruppes "+amount);
        System.out.println("Remaining balance: "+balance);
    }
}
}
public class OnlineBanking{
public static void main(String [] args){
BankAccount a=new BankAccount(5000);
try{
a.withdrawl(6000);
}
catch(InsufficientFundsException e){
    System.out.println(e.getMessage());
}
}
}

