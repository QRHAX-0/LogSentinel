package logs;

import Enums.ServiceName;

public class TransactionLog extends SystemLog {
    private final int Amount;
    private final boolean TransactionStatus;

    public TransactionLog(ServiceName serviceName, int amount, boolean transactionStatus) {
        super(serviceName);
        this.Amount = amount;
        this.TransactionStatus = transactionStatus;
    }

    public int getAmount() {
        return Amount;
    }

    public boolean isTransactionStatus() {
        return TransactionStatus;
    }

    @Override
    public String getLogDetails() {
        String status = isTransactionStatus() ? "SUCCESS" : "FAILED";
        return String.format("Amount %d EGP - Status: %s", getAmount(), status);
    }
}
