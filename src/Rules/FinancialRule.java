package Rules;

import logs.SystemLog;
import logs.TransactionLog;

public class FinancialRule implements AuditRules{

    @Override
    public String checkRules(SystemLog log) {
        if(log instanceof TransactionLog && ((TransactionLog) log).getAmount() > 50000 && !((TransactionLog) log).isTransactionStatus()){
            return "High-Value Transaction Failure";
        }
        return "";
    }
}
