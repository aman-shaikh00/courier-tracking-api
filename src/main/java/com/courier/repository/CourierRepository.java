package com.courier.repository;

import com.courier.entity.Courier;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CourierRepository
        extends JpaRepository<Courier, Long> {

    Optional<Courier> findByTrackingNumber(
            String trackingNumber);
}