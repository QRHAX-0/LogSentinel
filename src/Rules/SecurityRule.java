package Rules;

import Enums.ThreatLevel;
import logs.SecurityLog;
import logs.SystemLog;

public class SecurityRule implements AuditRules{
    @Override
    public String checkRules(SystemLog log) {
        if (log instanceof SecurityLog && ((SecurityLog) log).getThreatLevel()== ThreatLevel.HIGH){
            return "Immediate Security Breach";
        }
        return "";

    }
}
