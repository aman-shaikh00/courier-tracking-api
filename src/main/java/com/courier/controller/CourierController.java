package com.courier.controller;

import com.courier.dto.CourierRequest;
import com.courier.dto.OtpRequest;
import com.courier.entity.Courier;
import com.courier.entity.TrackingHistory;
import com.courier.service.CourierService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/couriers")
@RequiredArgsConstructor
public class CourierController {

    private final CourierService courierService;

    @PostMapping
    public Courier bookCourier(
            @RequestBody CourierRequest request){

        return courierService.bookCourier(request);
    }

    @PutMapping("/{id}/pickup")
    public Courier pickup(
            @PathVariable Long id){

        return courierService.pickup(id);
    }

    @PutMapping("/{id}/transit")
    public Courier transit(
            @PathVariable Long id){

        return courierService.transit(id);
    }

    @PutMapping("/{id}/out-for-delivery")
    public Courier outForDelivery(
            @PathVariable Long id){

        return courierService.outForDelivery(id);
    }

    @PutMapping("/{id}/deliver")
    public Courier deliver(
            @PathVariable Long id,
            @RequestBody OtpRequest request){

        return courierService.deliver(id, request);
    }

    @GetMapping("/{trackingNumber}")
    public Courier track(
            @PathVariable String trackingNumber){

        return courierService.track(trackingNumber);
    }

    @GetMapping("/{id}/history")
    public List<TrackingHistory> history(
            @PathVariable Long id){

        return courierService.history(id);
    }
}