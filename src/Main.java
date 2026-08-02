import Enums.ServiceName;
import Enums.ThreatLevel;
import Rules.FinancialRule;
import Rules.SecurityRule;
import Rules.SystemRule;
import logs.SecurityLog;
import logs.SystemLog;
import logs.TransactionLog;

public class Main {
    public static void main(String[] args) {
        LogAnalyzer analyzer = new LogAnalyzer();

        analyzer.addRule(new FinancialRule());
        analyzer.addRule(new SecurityRule());
        analyzer.addRule(new SystemRule());

        SystemLog failedTransaction = new TransactionLog(ServiceName.Payment, 60000, false);
        SystemLog highThreatLog = new SecurityLog(ServiceName.Auth, "192.168.1.100", ThreatLevel.HIGH);
        SystemLog dbLog = new SystemLog(ServiceName.Database);
        SystemLog successTransaction = new TransactionLog(ServiceName.Payment, 20000, true);

        analyzer.processObservation(failedTransaction);
        analyzer.processObservation(highThreatLog);
        analyzer.processObservation(dbLog);
        analyzer.processObservation(successTransaction);

        System.out.println("\n--- Final System Statistics ---");
        analyzer.SystemLogs.forEach((flag, count) -> {
            System.out.println(flag + " : " + count + " Times");
        });
    }
}