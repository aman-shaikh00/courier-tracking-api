package com.courier.service;

import com.courier.dto.CourierRequest;
import com.courier.dto.OtpRequest;
import com.courier.entity.*;
import com.courier.repository.CourierRepository;
import com.courier.repository.TrackingHistoryRepository;
import com.courier.util.TrackingNumberGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class CourierService {

    private final CourierRepository courierRepository;
    private final TrackingHistoryRepository historyRepository;

    public Courier bookCourier(CourierRequest request){

        Courier courier = Courier.builder()
                .trackingNumber(
                        TrackingNumberGenerator.generate())
                .senderName(request.getSenderName())
                .receiverName(request.getReceiverName())
                .source(request.getSource())
                .destination(request.getDestination())
                .packageWeight(request.getPackageWeight())
                .status(CourierStatus.BOOKED)
                .currentLocation(request.getSource())
                .createdAt(LocalDateTime.now())
                .build();

        courier = courierRepository.save(courier);

        saveHistory(courier);

        return courier;
    }

    @Transactional
    public Courier pickup(Long id){

        Courier courier =
                courierRepository.findById(id)
                        .orElseThrow();

        if(courier.getStatus() != CourierStatus.BOOKED){

            throw new RuntimeException(
                    "Courier must be BOOKED");
        }

        courier.setStatus(CourierStatus.PICKED_UP);

        saveHistory(courier);

        return courierRepository.save(courier);
    }

    @Transactional
    public Courier transit(Long id){

        Courier courier =
                courierRepository.findById(id)
                        .orElseThrow();

        if(courier.getStatus() != CourierStatus.PICKED_UP){

            throw new RuntimeException(
                    "Courier must be PICKED_UP");
        }

        courier.setStatus(CourierStatus.IN_TRANSIT);

        saveHistory(courier);

        return courierRepository.save(courier);
    }

    @Transactional
    public Courier outForDelivery(Long id){

        Courier courier =
                courierRepository.findById(id)
                        .orElseThrow();

        if(courier.getStatus() != CourierStatus.IN_TRANSIT){

            throw new RuntimeException(
                    "Courier must be IN_TRANSIT");
        }

        courier.setStatus(
                CourierStatus.OUT_FOR_DELIVERY);

        courier.setDeliveryOtp(
                1000 + new Random().nextInt(9000));

        saveHistory(courier);

        return courierRepository.save(courier);
    }

    @Transactional
    public Courier deliver(
            Long id,
            OtpRequest request){

        Courier courier =
                courierRepository.findById(id)
                        .orElseThrow();

        if(courier.getStatus()
                != CourierStatus.OUT_FOR_DELIVERY){

            throw new RuntimeException(
                    "Courier is not out for delivery");
        }

        if(!courier.getDeliveryOtp()
                .equals(request.getOtp())){

            throw new RuntimeException(
                    "Invalid OTP");
        }

        courier.setStatus(
                CourierStatus.DELIVERED);

        saveHistory(courier);

        return courierRepository.save(courier);
    }

    public Courier track(
            String trackingNumber){

        return courierRepository
                .findByTrackingNumber(
                        trackingNumber)
                .orElseThrow();
    }

    public List<TrackingHistory> history(
            Long courierId){

        return historyRepository
                .findByCourierId(courierId);
    }

    private void saveHistory(
            Courier courier){

        TrackingHistory history =
                TrackingHistory.builder()
                        .courier(courier)
                        .status(courier.getStatus())
                        .location(
                                courier.getCurrentLocation())
                        .updatedAt(
                                LocalDateTime.now())
                        .build();

        historyRepository.save(history);
    }

}