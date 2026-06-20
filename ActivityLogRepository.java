package com.example.inm.repository;

import com.example.inm.model.ActivityLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ActivityLogRepository extends JpaRepository<ActivityLog, Long> {

    // Get all activities ordered by timestamp (newest first)
    List<ActivityLog> findAllByOrderByTimestampDesc();

    // Get top 10 recent activities
    List<ActivityLog> findTop10ByOrderByTimestampDesc();

    // Get activities by username
    List<ActivityLog> findByUsernameOrderByTimestampDesc(String username);

    // Get activities between dates
    List<ActivityLog> findByTimestampBetween(LocalDateTime start, LocalDateTime end);

    // Get activities by action type
    List<ActivityLog> findByAction(String action);

    // Count activities by action
    @Query("SELECT a.action, COUNT(a) FROM ActivityLog a GROUP BY a.action")
    List<Object[]> countActivitiesByAction();
}