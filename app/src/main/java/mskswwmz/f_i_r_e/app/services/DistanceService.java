package mskswwmz.f_i_r_e.app.services;

import com.google.maps.model.LatLng;

import mskswwmz.f_i_r_e.app.entities.TravelInfo;

public interface DistanceService {
    TravelInfo getDistanceAndTime(String originAddress, String destinationAddress);
    LatLng getLocationCoordinates(String location);
}