package com.rideshare.matching_service.event;
/*
* Event published to event kafka topic ride.matched
* and consumed by =ride servce to udate the ride with assgined driver
* */

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
@AllArgsConstructor
public class RideMatchedEvent {
   private String rideId;
   private String riderId;
   private String driverId;
   private double driverLatitude;
   private double driverLongitude;
   private double distanceToPickupKm;



}
