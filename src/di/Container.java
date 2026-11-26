package di;

import accounts.BusinessAccountFactory;
import accounts.CurrentAccountFactory;
import accounts.SavingAccountFactory;
import accounts.StudentAccountFactory;
import accounts.serialization.*;
import accounts.services.AccountNumberService;
import accounts.services.AccountService;
import currency.CurrencyConversion;
import currency.CurrencyList;
import notifiers.ConsoleNotifier;
import people.AccountOwnerFactory;
import people.OwnerService;
import transfers.TransferFactory;
import transfers.TransferLoggerService;

public class Container {
    public AccountNumberService accountNumberService=new AccountNumberService();
    public AccountOwnerFactory accountOwnerFactory=new AccountOwnerFactory();
    public OwnerService ownerService=new OwnerService();
    public CurrentAccountFactory currentAccountFactory = new CurrentAccountFactory();
    public StudentAccountFactory studentAccountFactory = new StudentAccountFactory();
    public BusinessAccountFactory businessAccountFactory = new BusinessAccountFactory();
    public SavingAccountFactory savingAccountFactory = new SavingAccountFactory();
    public AccountService accountService=new AccountService();
    public TransferFactory transferFactory=new TransferFactory();
    public TransferLoggerService transferLoggerService=new TransferLoggerService();
    public BankAccountSerializeFactory bankAccountSerializeFactory=new BankAccountSerializeFactory();
    public BankAccountJsonSerializationService bankAccountJsonSerializationService=new BankAccountJsonSerializationService();
    public BankAccountXmlSerializationService bankAccountXmlSerializationService = new BankAccountXmlSerializationService();
    public BankAccountGsonSerializationService bankAccountGsonSerializationService = new BankAccountGsonSerializationService();
    public BankAccountXml2SerializationService bankAccountXml2SerializationService = new BankAccountXml2SerializationService();
    public ConsoleNotifier consoleNotifier=new ConsoleNotifier();
    public CurrencyList currencyList=new CurrencyList();
    public CurrencyConversion currencyConversion = new CurrencyConversion();

}
