import accounts.BankAccount;
import accounts.serialization.BankAccountGsonSerializationService;
import accounts.serialization.BankAccountSerialize;
import accounts.serialization.BankAccountSerializeFactory;
import accounts.services.AccountService;
import accounts.services.BrowseAccounts;
import com.coreoz.wisp.Scheduler;
import com.coreoz.wisp.schedule.Schedules;
import com.google.inject.Inject;
import currency.CurrencyConversion;
import notifiers.Notifier;
import people.AccountOwner;
import people.OwnerService;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class App {
    @Inject
    private OwnerService ownerService;
    @Inject
    private AccountService accountService;
    @Inject
    private Notifier notifier;
    @Inject
    private CurrencyConversion currencyConversion;
    @Inject
    private BankAccountSerializeFactory bankAccountSerializeFactory;
    @Inject
    private BankAccountGsonSerializationService bankAccountGsonSerializationService;
    @Inject
    private BankAccountGsonSerializationService bankAccountJsonSerializationService;
    @Inject
    private BankAccountGsonSerializationService bankAccountXmlSerializationService;
    @Inject
    public BankAccountGsonSerializationService bankAccountXml2SerializationService;
    @Inject
    public BrowseAccounts browseAccounts;


    public void run(){
        AccountOwner owner = ownerService.createAccountOwner("Rhiannon","Jones");
        accountService.createCurrentAccount(owner, "USD");
        accountService.createStudentAccount(owner, "USD", 500, "Delta");
        accountService.createSavingAccount(owner, "USD",100);
        accountService.createBusinessAccount(owner, "USD",300);
        accountService.createBusinessAccount(owner,"USD");

        //IAccountService accountServiceWithLogging=new LoggingAccountService(accountService);
        //accountServiceWithLogging.createCurrentAccount(owner);
        //IAccountService accountServiceLoggingWithTime=new LoggingWithTimeAccountService(accountService);
        //accountServiceLoggingWithTime.createCurrentAccount(owner);
        //IAccountService accountServiceMixLogging=new LoggingAccountService(accountServiceLoggingWithTime);
        //accountServiceMixLogging.createCurrentAccount(owner);


        List<BankAccount> accounts=accountService.getAccounts();
        List<BankAccountSerialize> serializeList=new ArrayList<>();

        BankAccount account3 = accounts.get(1);
        currencyConversion.convertAccount("CZK", account3);

        for (BankAccount account: accounts){
            notifier.notify(account.getBalance()+" "+account.getCurrency()+ " "+
                    currencyConversion.convert(account.getCurrency(), "CZK", account.getBalance())+" CZK");
            BankAccountSerialize bac=bankAccountSerializeFactory.createBankAccountSerialize(account);
            serializeList.add(bac);
        }
        //notifier.notify(bankAccountJsonSerializationService.serializeall(serializeList));
        //notifier.notify(bankAccountXmlSerializationService.serializeall(serializeList));
        //notifier.notify(bankAccountGsonSerializationService.serializeall(serializeList));
        //notifier.notify(bankAccountXml2SerializationService.serializeall(serializeList));
        //boolean running = true;
        Scheduler scheduler = new Scheduler();
        scheduler.schedule(
                () -> browseAccounts.getSavingsAccounts(),
                Schedules.fixedDelaySchedule(Duration.ofMinutes(1))
        );
        //while(running){
        //    try {
        //        Thread.sleep(60_000);
        //        browseAccounts.getSavingsAccounts();
        //    } catch (InterruptedException e) {
        //        Thread.currentThread().interrupt();
        //        running = false; // Exit loop if thread is interrupted
        //    }
        //}
    }
}
