package accounts.services;

import accounts.BankAccount;
import accounts.SavingAccount;
import com.google.inject.Inject;
import transfers.Transferservice;

public class BrowseAccounts {
    @Inject
    private AccountService accountService;
    @Inject
    private InterestService interestService;
    @Inject
    private Transferservice transferservice;

    public void getSavingsAccounts(){
        for (BankAccount account: accountService.accounts){
            if (account instanceof SavingAccount){
                double add = interestService.countInterest(account);
                transferservice.add(account,add);
            }
        }
    }
}
