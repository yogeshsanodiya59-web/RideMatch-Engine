package com.rideshare.rideservice.event;

/*
* EVENT PUBLISH TO KAFKA
* AND MATCHING SERVICE CONSUMES THIS EVENT */
//TOPIC ride.requested


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.kafka.common.metrics.stats.SampledStat;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class RideRequestedEvent {

    private String rideId;
    private String riderId;


//    PICKUP
    private double pickupLatitude;
    private double pickupLongitude;
    private String pickupAddress;

//    DROP
    private double dropLatitude;
    private double dropLongitude;
    private String dropAddress;

}
