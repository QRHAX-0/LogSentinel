import Rules.AuditRules;
import logs.SystemLog;
import logs.TransactionLog;

import java.util.ArrayList;
import java.util.HashMap;

public class LogAnalyzer {
    ArrayList<AuditRules> rules =new ArrayList<>();
    HashMap<String, Integer>SystemLogs = new HashMap<>();

    public void processObservation(SystemLog log) {
        ArrayList<String> logs = new ArrayList<>();

        for(AuditRules rule:rules){
            String auditing = rule.checkRules(log);
            if(!auditing.isEmpty()){
                logs.add(auditing);
                int currentCount = SystemLogs.getOrDefault(auditing, 0);
                SystemLogs.put(auditing, currentCount + 1);
            }
        }

        System.out.printf("Audit Report for Log ID: LOG-%d%n", log.getLogId());
        System.out.printf("Type: %s | Service: %s%n", log.getClass().getSimpleName(), log.getServiceName());

        System.out.printf("Details: %s%n", log.getLogDetails());

        System.out.println("-----------------------------");

        if (!logs.isEmpty()) {
            System.out.printf("Flags Triggered (%d):%n", logs.size());
            for (String flag : logs) {
                System.out.println("- " + flag);
            }
        } else {
            System.out.println("Flags Triggered (0): None");
        }

        System.out.println("-----------------------------");
        System.out.println("Status: Audited Successfully\n");
    }

    public void addRule( AuditRules rule) {
        this.rules.add(rule);
    }
}
