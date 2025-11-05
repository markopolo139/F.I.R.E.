package mskswwmz.f_i_r_e.app.services;

import mskswwmz.f_i_r_e.app.entities.TravelInfo;

public interface DistanceService {
    TravelInfo getDistanceAndTime(String originAddress, String destinationAddress);
}