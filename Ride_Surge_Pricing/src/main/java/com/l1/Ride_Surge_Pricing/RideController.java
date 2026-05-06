package com.l1.Ride_Surge_Pricing;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class RideController {
    @Autowired
    RideService rideService;
  @GetMapping("/api")
  public ResponseEntity<RideResponse> getSurgeRides(){
      return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(rideService.getSurgeRides());
  }

}
