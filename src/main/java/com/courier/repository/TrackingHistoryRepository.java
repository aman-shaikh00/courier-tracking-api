package com.courier.repository;

import com.courier.entity.TrackingHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TrackingHistoryRepository
        extends JpaRepository<TrackingHistory, Long> {

    List<TrackingHistory> findByCourierId(
            Long courierId);
}