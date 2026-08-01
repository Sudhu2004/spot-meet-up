package com.meetupoptimizer.scheduler;

import com.meetupoptimizer.domain.model.Room;
import com.meetupoptimizer.service.RoomService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class RoomCleanupScheduler {

    private static final Logger log = LoggerFactory.getLogger(RoomCleanupScheduler.class);

    private final RoomService roomService;

    @Value("${app.room.cleanup-after-expiry-days:7}")
    private int cleanupAfterDays;

    public RoomCleanupScheduler(RoomService roomService) {
        this.roomService = roomService;
    }

    @Scheduled(cron = "0 0 2 * * *")
    public void cleanupExpiredRooms() {
        LocalDateTime cutoff = LocalDateTime.now().minusDays(cleanupAfterDays);
        List<Room> expired = roomService.findExpiredRooms(cutoff);
        log.info("Cleanup: found {} expired rooms to archive/delete", expired.size());
        for (Room room : expired) {
            try {
                roomService.archiveRoom(room.getId());
                log.info("Archived room {} ({})", room.getRoomCode(), room.getName());
            } catch (Exception e) {
                log.error("Failed to archive room {}", room.getRoomCode(), e);
            }
        }
    }
}
