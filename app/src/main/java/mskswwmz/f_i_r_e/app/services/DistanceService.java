package mskswwmz.f_i_r_e.app.services;

import com.google.maps.model.LatLng;

import mskswwmz.f_i_r_e.app.entities.TravelInfo;
import mskswwmz.f_i_r_e.app.exceptions.DistanceServiceException;

public interface DistanceService {
    TravelInfo getDistanceAndTime(LatLng originAddress, LatLng destinationAddress) throws DistanceServiceException;
    LatLng getLocationCoordinates(String location);
}