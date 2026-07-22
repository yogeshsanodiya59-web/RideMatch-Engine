package com.rideshare.rideservice.dto;

import com.rideshare.rideservice.model.RideStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor

public class RideResponse {


    private String id;
    private String riderid ;
    private String driverid;
    private double pickupLatitute;

    private double pickupLongitute;
    private String pickupAddress;
    private double dropLatitude;
    private double dropLongitude;
    private String dropAddress;
//    Ride Status
    private RideStatus status;
    private double estimatedFare;
    private double actualFFare;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime startedAt;
    private LocalDateTime completedAt;
}
