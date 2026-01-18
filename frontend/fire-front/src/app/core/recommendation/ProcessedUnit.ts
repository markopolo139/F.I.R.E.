import {Unit, UnitStatistics} from './Unit';
import {VehicleType} from './VehicleType';
import {UnitExplanation} from './UnitExplanation';

export type ProcessedUnit = {
  unit: Unit;
  selectedVehicle: VehicleType;
  estimatedTravelDurationInSeconds: number;
  statistics: UnitStatistics;
  vehicleTypes: VehicleType[];
  explanation: UnitExplanation;
}
