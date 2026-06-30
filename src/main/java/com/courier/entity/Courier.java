package com.courier.entity;

import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;

import java.time.LocalDateTime;

@Entity
@Table(name = "couriers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Courier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String trackingNumber;

    private String senderName;

    private String receiverName;

    private String source;

    private String destination;

    private Double packageWeight;

    @Enumerated(EnumType.STRING)
    private CourierStatus status;

    private String currentLocation;

    private Integer deliveryOtp;

    private LocalDateTime createdAt;
    @JsonIgnore
    @OneToMany(mappedBy = "courier")
    private List<TrackingHistory> trackingHistory;
}