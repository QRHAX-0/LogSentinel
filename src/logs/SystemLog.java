package logs;

import Enums.ServiceName;
import java.time.LocalDateTime;

public class SystemLog {
    private static int counter = 0;
    private final int logId;
    private final LocalDateTime timestamp;
    private final ServiceName serviceName;

    public SystemLog(ServiceName serviceName) {
        this.serviceName = serviceName;
        this.logId = ++counter;
        this.timestamp = LocalDateTime.now();
    }

    public int getLogId() {
        return logId;
    }

    public ServiceName getServiceName() {
        return serviceName;
    }

    public String getLogDetails() {
        return "Standard System Operation";
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}