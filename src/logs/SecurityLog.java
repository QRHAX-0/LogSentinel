package logs;

import Enums.ServiceName;
import Enums.ThreatLevel;

public class SecurityLog extends SystemLog{
    private final String IP_Address;
    private final ThreatLevel threatLevel;

    public SecurityLog(ServiceName serviceName,String IP_Address ,ThreatLevel threatLevel) {
        super(serviceName);
        this.IP_Address = IP_Address;
        this.threatLevel = threatLevel;
    }
    public String getIP_Address() {
        return IP_Address;
    }

    public ThreatLevel getThreatLevel() {
        return threatLevel;
    }

    @Override
    public String getLogDetails() {
        return String.format("IP: %s - Threat Level: %s", getIP_Address(), getThreatLevel());
    }
}
