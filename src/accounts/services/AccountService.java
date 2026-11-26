package accounts.services;

import accounts.*;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import people.AccountOwner;

import java.util.ArrayList;
import java.util.List;
@Singleton
public class AccountService implements IAccountService{
    List<BankAccount> accounts = new ArrayList<>();
    @Inject
    CurrentAccountFactory currentAccountFactory;
    @Inject
    StudentAccountFactory studentAccountFactory;
    @Inject
    BusinessAccountFactory businessAccountFactory;
    @Inject
    SavingAccountFactory savingAccountFactory;

    public BankAccount createCurrentAccount(AccountOwner owner, String currency, double balance) {
        BankAccount bankAccount = currentAccountFactory.CreateCurrentAccount(owner, currency, balance);
        accounts.add(bankAccount);

        return bankAccount;
    }
    public BankAccount createCurrentAccount(AccountOwner owner, String currency) {
        BankAccount bankAccount = currentAccountFactory.CreateCurrentAccount(owner, currency);
        accounts.add(bankAccount);

        return bankAccount;
    }

    public BankAccount createStudentAccount(AccountOwner owner, String currency, double balance, String school) {
        BankAccount bankAccount = studentAccountFactory.CreateStudentAccount(owner, currency, balance, school);
        accounts.add(bankAccount);

        return bankAccount;
    }

    public BankAccount createStudentAccount(AccountOwner owner, String currency, String school) {
        BankAccount bankAccount = studentAccountFactory.CreateStudentAccount(owner, currency, school);
        accounts.add(bankAccount);

        return bankAccount;
    }

    public BankAccount createSavingAccount(AccountOwner owner, String currency, double balance) {
        BankAccount bankAccount = savingAccountFactory.CreateSavingAccount(owner, currency, balance);
        accounts.add(bankAccount);

        return bankAccount;
    }

    public BankAccount createSavingAccount(AccountOwner owner, String currency) {
        BankAccount bankAccount = savingAccountFactory.CreateSavingAccount(owner, currency);
        accounts.add(bankAccount);

        return bankAccount;
    }

    public BankAccount createBusinessAccount(AccountOwner owner, String currency, double balance) {
        BankAccount bankAccount = businessAccountFactory.CreateBusinesssAccount(owner, currency, balance);
        accounts.add(bankAccount);

        return bankAccount;
    }

    public BankAccount createBusinessAccount(AccountOwner owner, String currency) {
        BankAccount bankAccount = businessAccountFactory.CreateBusinesssAccount(owner, currency);
        accounts.add(bankAccount);

        return bankAccount;
    }

    public List<BankAccount> getAccounts() {
        return accounts;
    }
}
