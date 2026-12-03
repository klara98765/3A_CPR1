package accounts.services;

import accounts.BankAccount;
import com.google.inject.Inject;

public class InterestService {
    @Inject
    private BrowseAccounts browseAccounts;

    double monthlyInterest = 0.03;
    double tax = 0.15;

    public double countInterest(BankAccount account){
        double balance=account.getBalance();
        double interest = balance * monthlyInterest;
        double interestWithTax = interest * (1-tax);
        return interestWithTax;
    }
}
