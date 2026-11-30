package asia.bbtlry.lab.controller;

import asia.bbtlry.lab.common.Result;
import asia.bbtlry.lab.service.StatsService;
import asia.bbtlry.lab.vo.DeviceUsageVO;
import asia.bbtlry.lab.vo.TrendPointVO;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/stats")
public class StatsController {

    private final StatsService statsService;

    public StatsController(StatsService statsService) {
        this.statsService = statsService;
    }

    @GetMapping("/devices/usage")
    @PreAuthorize("hasRole('ADMIN')")
    public Result<List<DeviceUsageVO>> deviceUsage() {
        return Result.success(statsService.deviceUsage());
    }

    @GetMapping("/reservations/trend")
    @PreAuthorize("hasRole('ADMIN')")
    public Result<List<TrendPointVO>> reservationTrend(
            @RequestParam(defaultValue = "7") int days) {
        return Result.success(statsService.reservationTrend(days));
    }
}
