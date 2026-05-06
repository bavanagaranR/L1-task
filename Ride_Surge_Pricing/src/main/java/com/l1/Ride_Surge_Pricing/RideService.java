package com.l1.Ride_Surge_Pricing;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RideService {

List<Ride> rides= Arrays.asList(new Ride(1, 200, true, 60),new Ride(2,300,true,80),new Ride(2,150,false,40));


    public RideResponse getSurgeRides()
    {
        List<Ride> surge=rides.stream().filter(r->r.isPeakTime() && r.getDemand()>50).map(r->  {
            r.setFare(r.getFare()+(r.getFare()*0.25));
            return r;
        }).toList();
      double tf=0;
//      for(Ride s:surge){
//          tf+=s.getFare();
//      }
        tf=surge.stream().mapToDouble(Ride::getFare).sum();
      int tr=surge.size();

      return new RideResponse(tr,tf,surge);

    }



}
