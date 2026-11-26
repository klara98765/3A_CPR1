package currency;

import accounts.BankAccount;
import com.google.inject.Inject;
import notifiers.ConsoleNotifier;

public class CurrencyConversion {
    @Inject
    CurrencyList currencyList;
    @Inject
    ConsoleNotifier consoleNotifier;

    public double convert(String currencyFrom, String currencyTo, double amount){
        double currencyFromValue;
        double currencyToValue;
        if(currencyList.currencyMap.containsKey(currencyFrom) && currencyList.currencyMap.containsKey(currencyTo)){
            currencyFromValue=currencyList.currencyMap.get(currencyFrom);
            currencyToValue=currencyList.currencyMap.get(currencyTo);
            return convertMoney(currencyFromValue,currencyToValue,amount);
        }else{
            consoleNotifier.notify("There was an error, money wasn't converted.");
            return amount;
        }
    }

    public double convertMoney(double convertFrom, double convertTo, double amount){
        double inUSD = amount/convertFrom;
        double finalMoney=inUSD*convertTo;
        return finalMoney;
    }

    public BankAccount convertAccount(String currencyTo, BankAccount account){
        double newBalance=convert(account.getCurrency(),currencyTo, account.getBalance());
        account.changeBalance(newBalance);
        account.changeCurrency(currencyTo);
        return account;
    }
}
