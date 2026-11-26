package accounts;

import accounts.services.AccountNumberService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import people.AccountOwner;
@Singleton
public class SavingAccountFactory {
    @Inject
    AccountNumberService accountNumberService;

    public SavingAccount CreateSavingAccount(AccountOwner owner, String currency, double balance){
        String number= accountNumberService.GenerateAccountNumber();
        SavingAccount ba=new SavingAccount(number, currency, owner, balance);
        return ba;
    }
    public SavingAccount CreateSavingAccount(AccountOwner owner, String currency){
        String number= accountNumberService.GenerateAccountNumber();
        SavingAccount ba=new SavingAccount(number, currency, owner);
        return ba;
    }
}
