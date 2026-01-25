export type LogEvent = {
  type: "RawReport" | "UnitsWithEstimatedTravelTime" | "ProcessedUnits" | "ProcessedReport" | "RequiredVehicleTypes" | "AdditionalUnitsWithEstimatedTravelTime" | "AdditionalProcessedUnits";
  data: any;
  timestamp: Date;
}
