package accounts;

import accounts.services.AccountNumberService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import people.AccountOwner;
@Singleton
public class StudentAccountFactory {
    @Inject
    AccountNumberService accountNumberService;

    public StudentAccount CreateStudentAccount(AccountOwner owner, String currency, double balance, String school){
        String number= accountNumberService.GenerateAccountNumber();
        StudentAccount ba=new StudentAccount(number, currency, owner, balance, school);
        return ba;
    }
    public StudentAccount CreateStudentAccount(AccountOwner owner, String currency, String school){
        String number= accountNumberService.GenerateAccountNumber();
        StudentAccount ba=new StudentAccount(number, currency, owner, school);
        return ba;
    }
}
