package com.rideshare.matching_service.dto;
/*
* Response reciedvde from Location Service
* Whwen querying for nearby drivers
* */

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class NearByDriverResponse {

    private String driverId;
    private double distanceInKm;
    private double latitude;
    private double longitude;

}
