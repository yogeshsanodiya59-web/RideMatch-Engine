package com.rideshare.matching_service.event;


/*Event consumed form kafka topic ride.requested
* published by ride service when a rider requestes a ride*/

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
//import org.springframework.data.redis.core.index.PathBasedRedisIndexDefinition;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RideRequestedEvent {

    private String riderId;
    private String rideId;
    private double pickupLatitude;
    private double pickupLongitude;
    private String pickupAddress;
    private double dropLatitude;
    private double dropLongitude;
    private String dropAddress;
}
