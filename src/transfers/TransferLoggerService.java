package transfers;

import accounts.BankAccount;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.ArrayList;
import java.util.List;
@Singleton
public class TransferLoggerService {
    private List<Transfer> transferHistory = new ArrayList<>();
    @Inject
    TransferFactory transferFactory;

    public void addToHistory(BankAccount accountFrom, BankAccount accountTo, double amount){
        transferHistory.add(transferFactory.CreateTransfer(accountFrom, accountTo, amount));
    }

    public List<Transfer> getTransferHistory() {
        return transferHistory;
    }
}
