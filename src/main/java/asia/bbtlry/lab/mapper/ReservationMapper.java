package asia.bbtlry.lab.mapper;

import asia.bbtlry.lab.entity.Device;
import asia.bbtlry.lab.entity.Reservation;
import asia.bbtlry.lab.vo.DeviceUsageVO;
import asia.bbtlry.lab.vo.TrendPointVO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface ReservationMapper extends BaseMapper<Reservation> {
    @Select("""
          SELECT r.device_id AS deviceId,
                 d.name      AS deviceName,
                 COUNT(*)    AS usageCount
          FROM reservation r
          JOIN device d ON d.id = r.device_id
          WHERE r.status IN ('APPROVED', 'COMPLETED')
          GROUP BY r.device_id, d.name
          ORDER BY usageCount DESC
          LIMIT 10
          """)
    List<DeviceUsageVO> selectDeviceUsage();

    @Select("""
          SELECT DATE(created_at) AS date,
                 COUNT(*)        AS TOTAL
          FROM reservation 
          WHERE created_at >= #{start}
          GROUP BY DATE(created_at)
          ORDER BY date
          """)
    List<TrendPointVO> selectDailyCount(@Param("start") LocalDateTime start);
}