package accounts;

import accounts.services.AccountNumberService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import people.AccountOwner;
@Singleton
public class CurrentAccountFactory {
    @Inject
    AccountNumberService accountNumberService;

    public CurrentAccount CreateCurrentAccount(AccountOwner owner, String currency, double balance){
        String number= accountNumberService.GenerateAccountNumber();
        CurrentAccount ba=new CurrentAccount(number, currency, owner, balance);
        return ba;
    }
    public CurrentAccount CreateCurrentAccount(AccountOwner owner, String currency){
        String number= accountNumberService.GenerateAccountNumber();
        CurrentAccount ba=new CurrentAccount(number, currency, owner);
        return ba;
    }
}
