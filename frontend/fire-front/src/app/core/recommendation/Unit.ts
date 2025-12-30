import {TimeSlot} from './TimeSlot';

export type Unit = {
  name: string,
  location: string,
  latitude: number,
  longitude: number,
}

export type UnitStatistics = {
  dispatchEstimations: UnitStatisticsDispatchEstimation[];
}

export type UnitStatisticsDispatchEstimation = {
  timeSlot: TimeSlot;
  seconds: number;
}


