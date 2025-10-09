package design_patterns.structural.facade;

public class AccountService {
    public void getAccountDetails(String accountNumber) {
        System.out.println("Fetching account details for " + accountNumber);
    }
}
