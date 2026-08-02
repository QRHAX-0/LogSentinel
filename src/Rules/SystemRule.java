package Rules;

import Enums.ServiceName;
import logs.SystemLog;

public class SystemRule implements AuditRules{
    @Override
    public String checkRules(SystemLog log) {
        if(log.getServiceName() == ServiceName.Database){
            return "DB Activity Detected";
        }
        return "";
    }
}
