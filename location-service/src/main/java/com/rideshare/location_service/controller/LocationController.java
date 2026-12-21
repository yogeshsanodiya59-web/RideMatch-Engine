package com.rideshare.location_service.controller;

//
//import com.rideshare.matching_service.dto.DriverLocationRequest;
//import com.rideshare.matching_service.dto.NearByDriverResponse;
//import com.rideshare.matching_service.service.LocationService;
import com.rideshare.location_service.dto.DriverLocationRequest;
import com.rideshare.location_service.dto.NearByDriverResponse;
import com.rideshare.location_service.service.LocationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/locations")
@Slf4j
@RequiredArgsConstructor
public class LocationController {

    private final LocationService locationService;

//    driver ka phone will be calling thsi in evey 3 sec

    @PostMapping("/drivers/update")
    public ResponseEntity<String> updateDriverLocation(@RequestBody DriverLocationRequest driverLocationRequest){
       locationService.updateDriver(driverLocationRequest);
       return ResponseEntity.ok("Driver Location update");
    }

    @GetMapping("/drivers/nearby")
    public ResponseEntity<List<NearByDriverResponse>> getNearDrivers(
            @RequestParam double latitude,
            @RequestParam double longitude,
            @RequestParam (defaultValue = "5.0") double radius){
        return ResponseEntity.ok(locationService.findNearByDrivers(latitude,longitude, radius ));

    }

//    when the dirver goes to offline
    @DeleteMapping("/drivers/{driverId}")
    public ResponseEntity<String> removeDriver(@PathVariable String driverId){
        locationService.removeDriver(driverId);
        return ResponseEntity.ok("Driver removed Succesfully");
    }





}





