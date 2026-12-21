package com.rideshare.location_service.service;

//import com.rideshare.matching_service.dto.DriverLocationRequest;
//import com.rideshare.matching_service.dto.NearByDriverResponse;
import com.rideshare.location_service.dto.DriverLocationRequest;
import com.rideshare.location_service.dto.NearByDriverResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.data.geo.*;
import org.springframework.data.redis.connection.RedisGeoCommands;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class LocationService {

    private static final String DRIVERS_GEO_KEY = "drivers:locations";

    private final RedisTemplate<String, String> redisTemplate;

    public void updateDriver(DriverLocationRequest driverLocationRequest) {

        log.info("Updating location for driver : {}",
                driverLocationRequest.getDriverId());

        // Redis GEO -> Longitude first, Latitude second
        Point driverPoint = new Point(
                driverLocationRequest.getLongitude(),
                driverLocationRequest.getLatitude()
        );

        redisTemplate.opsForGeo().add(
                DRIVERS_GEO_KEY,
                driverPoint,
                driverLocationRequest.getDriverId()
        );

        log.info("Locations updated for driver : {}",driverLocationRequest.getDriverId());
    }

//    Finidning the riders givern undewr particular default 5 radius
//    calling geo redis commands

    public  List<NearByDriverResponse> findNearByDrivers(
            double latitude,
            double longitude,
            double radiusInKm) {
        log.info("Finding drivers near lat: {} long:{} withing  {}km", latitude ,longitude ,radiusInKm);

//        double radiusInKm = 0;
        Circle searchArea = new Circle(
                new Point(longitude ,latitude),
                new Distance(radiusInKm , Metrics.KILOMETERS)
        );
        GeoResults<RedisGeoCommands.GeoLocation<String >> results =
                redisTemplate.opsForGeo().radius(
                        DRIVERS_GEO_KEY,
                        searchArea,
                        RedisGeoCommands.GeoRadiusCommandArgs.newGeoRadiusArgs()
                                .includeCoordinates()
                                .includeDistance()
                                .sortAscending()
                                .limit(10)
                );
        List<NearByDriverResponse> nearbyDrivers = new ArrayList<>();

        if(results!=null){
            results.getContent().forEach(result -> {
                RedisGeoCommands.GeoLocation<String>location = result.getContent();
                nearbyDrivers.add(new NearByDriverResponse(
                        location.getName(),
                        location.getPoint().getY(),
                        location.getPoint().getX(),
                        result.getDistance().getValue()
                ));
            });
        }

        log.info("Found {} drivers nearby " , nearbyDrivers.size());

        return nearbyDrivers;
    }
//    Remove driver when they go offiline
//    Maps to Redis ZERM commands

    public void removeDriver(String driverId) {

        redisTemplate.opsForGeo().remove(
                DRIVERS_GEO_KEY,
                driverId
        );
    }

}