package people;

import accounts.BankAccount;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.ArrayList;
import java.util.List;
@Singleton
public class OwnerService {
    List<AccountOwner> people = new ArrayList<>();

    @Inject
    AccountOwnerFactory accountOwnerFactory;


    public AccountOwner createAccountOwner(String name, String lastname){
        AccountOwner accountOwner=accountOwnerFactory.CreateAccountOwner(name, lastname);
        people.add(accountOwner);
        return accountOwner;
    }


    public List<AccountOwner> getPeople(){
        return people;
    }
}
