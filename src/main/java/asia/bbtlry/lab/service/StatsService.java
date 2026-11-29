package asia.bbtlry.lab.service;

import asia.bbtlry.lab.mapper.ReservationMapper;
import asia.bbtlry.lab.vo.DeviceUsageVO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StatsService {

    private final ReservationMapper reservationMapper;

    public StatsService(ReservationMapper reservationMapper) {
        this.reservationMapper = reservationMapper;
    }

    public List<DeviceUsageVO> deviceUsage() {
        return reservationMapper.selectDeviceUsage();
    }
}
