package asia.bbtlry.lab.vo;

import lombok.Data;

@Data
public class DeviceUsageVO {
    private Long deviceId;
    private String deviceName;
    private Long usageCount;
}
