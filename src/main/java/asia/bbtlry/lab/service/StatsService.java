package asia.bbtlry.lab.service;

import asia.bbtlry.lab.common.ErrorCode;
import asia.bbtlry.lab.exception.BusinessException;
import asia.bbtlry.lab.mapper.ReservationMapper;
import asia.bbtlry.lab.vo.DeviceUsageVO;
import asia.bbtlry.lab.vo.TrendPointVO;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class StatsService {

    private final ReservationMapper reservationMapper;

    public StatsService(ReservationMapper reservationMapper) {
        this.reservationMapper = reservationMapper;
    }

    public List<DeviceUsageVO> deviceUsage() {
        return reservationMapper.selectDeviceUsage();
    }

    public List<TrendPointVO> reservationTrend(int days) {
        if (days < 1 || days > 30) {
            throw new BusinessException(ErrorCode.INVALID_PARAM);
        }

        LocalDate end = LocalDate.now();
        LocalDate start = end.minusDays(days - 1);

        List<TrendPointVO> rows = reservationMapper.selectDailyCount(start.atStartOfDay());

        Map<LocalDate, Long> countByDate = rows.stream()
                .collect(Collectors.toMap(TrendPointVO::getDate, TrendPointVO::getTotal));

        List<TrendPointVO> result = new ArrayList<>();
        for (LocalDate d = start; !d.isAfter(end); d = d.plusDays(1)) {
            result.add(new TrendPointVO(d, countByDate.getOrDefault(d, 0L)));
        }
        return result;
    }
}
