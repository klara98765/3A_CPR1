package accounts;

import accounts.services.AccountNumberService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import people.AccountOwner;
@Singleton
public class BusinessAccountFactory {
    @Inject
    AccountNumberService accountNumberService;

    public BusinessAccount CreateBusinesssAccount(AccountOwner owner, String currency, double balance){
        String number= accountNumberService.GenerateAccountNumber();
        BusinessAccount ba=new BusinessAccount(number, currency, owner, balance);
        return ba;
    }

    public BusinessAccount CreateBusinesssAccount(AccountOwner owner, String currency){
        String number= accountNumberService.GenerateAccountNumber();
        BusinessAccount ba=new BusinessAccount(number, currency, owner);
        return ba;
    }
}
