CREATE TABLE IF NOT EXISTS raw_report (
    id INT AUTO_INCREMENT PRIMARY KEY,
    report_time TIMESTAMP NOT NULL,
    location TEXT NOT NULL,
    description TEXT NOT NULL
);

CREATE TABLE IF NOT EXISTS processed_report (
    id INT AUTO_INCREMENT PRIMARY KEY,
    report_time TIMESTAMP NOT NULL,
    casualty_quantity_type ENUM('NO_INFO', 'ZERO', 'ONE', 'TWO_THREE', 'FOUR_SIX', 'SIX_PLUS', 'MASS') NOT NULL,
    raw_report_id INT,
    FOREIGN KEY (raw_report_id) REFERENCES raw_report(id)
);

CREATE TABLE IF NOT EXISTS processed_report_incident_types (
    report_id INT,
    incident_type ENUM(
       'STRUCTURE_FIRE','WILDLAND_FIRE','TRAFFIC_ACCIDENT','MEDICAL','WATER_ICE','HIGH_ALTITUDE','HAZMAT','SEARCH_RESCUE','WINDFALL','FLOOD'
    ) NOT NULL,
    PRIMARY KEY (report_id, incident_type),
    FOREIGN KEY (report_id) REFERENCES processed_report(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS unit (
   id INT AUTO_INCREMENT PRIMARY KEY,
   `name` TEXT NOT NULL,
   location TEXT NOT NULL
);

CREATE TABLE IF NOT EXISTS firefighter (
   id INT AUTO_INCREMENT PRIMARY KEY,
   unit_id INT,
   FOREIGN KEY (unit_id) REFERENCES unit(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS firefighter_training_types (
    firefighter_id INT,
    training_type ENUM('FIRST_AID','DRIVER_C','TECHNICAL','RESCUE','HAZMAT','HEIGHT','COMMAND','DRIVER','WATER','ICE') NOT NULL,
    PRIMARY KEY (firefighter_id, training_type),
    FOREIGN KEY (firefighter_id) REFERENCES firefighter(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS vehicle (
    id INT AUTO_INCREMENT PRIMARY KEY,
    unit_id INT,
    `type` ENUM('GLM','GLBA','GLBM','GBA','GBM','GCBA','GCBM','GPr','GCPr','SH','SD','SDź','SCDź','SLRt','SRt','SCRt','SRmed','SRw','SLRw','SRwys','SRchem','SCRchem','SLRchem','SRp','SKn','SCKn','SPgaz','SW','SDł','SLOp','SCKw','SLRr') NOT NULL,
    offroad_capability ENUM('URBAN', 'CROSSROAD', 'OFFROAD') NOT NULL,
    FOREIGN KEY (unit_id) REFERENCES unit(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS incident (
    id INT AUTO_INCREMENT PRIMARY KEY,
    is_false_alarm BOOLEAN NOT NULL DEFAULT false,
    processed_report_id INT,
    FOREIGN KEY (processed_report_id) REFERENCES processed_report(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS incident_deployment (
    id INT AUTO_INCREMENT PRIMARY KEY,
    incident_id INT,
    unit_id INT,
    alert_time TIMESTAMP NOT NULL,
    UNIQUE (incident_id, unit_id),
    FOREIGN KEY (incident_id) REFERENCES incident(id) ON DELETE CASCADE,
    FOREIGN KEY (unit_id) REFERENCES unit(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS incident_deployment_vehicles (
    id INT AUTO_INCREMENT PRIMARY KEY,
    incident_deployment_id INT,
    vehicle_id INT,
    departure_time TIMESTAMP NULL DEFAULT NULL,
    arrival_time TIMESTAMP NULL DEFAULT NULL,
    UNIQUE (incident_deployment_id, vehicle_id),
    FOREIGN KEY (incident_deployment_id) REFERENCES incident_deployment(id) ON DELETE CASCADE,
    FOREIGN KEY (vehicle_id) REFERENCES vehicle(id)
);

CREATE TABLE IF NOT EXISTS incident_deployment_vehicle_firefighters (
    incident_deployment_vehicle_id INT,
    firefighter_id INT,
    PRIMARY KEY (incident_deployment_vehicle_id, firefighter_id),
    FOREIGN KEY (incident_deployment_vehicle_id) REFERENCES incident_deployment_vehicles(id) ON DELETE CASCADE,
    FOREIGN KEY (firefighter_id) REFERENCES firefighter(id)
);