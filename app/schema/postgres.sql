-- ENUMS

DROP TYPE IF EXISTS casualty_quantity_type CASCADE;
CREATE type casualty_quantity_type AS ENUM (
    'NO_INFO', 'ZERO', 'ONE', 'TWO_THREE', 'FOUR_SIX', 'SIX_PLUS', 'MASS'
);

DROP TYPE IF EXISTS incident_type CASCADE;
CREATE TYPE incident_type AS ENUM (
    'STRUCTURE_FIRE',
    'WILDLAND_FIRE',
    'TRAFFIC_ACCIDENT',
    'MEDICAL',
    'WATER_ICE',
    'HIGH_ALTITUDE',
    'HAZMAT',
    'SEARCH_RESCUE',
    'WINDFALL',
    'FLOOD'
);

DROP TYPE IF EXISTS firefighter_training_type CASCADE;
-- Źródło: https://strazacki.pl/safety-tips/wiedza/jakie-szkolenia-i-w-jakim-zakresie-moze-odbyc-strazak-ochotnik-odpowiadamy/
CREATE TYPE firefighter_training_type AS ENUM ( -- Może zmiana nazwy? certification albo qualification - która bd najlepsza?
    'KDR', -- Kierujący Działaniami Ratowniczymi
    'KPP' -- Kwalifikowana Pierwsza Pomoc
);

DROP TYPE IF EXISTS vehicle_type CASCADE;
CREATE TYPE vehicle_type AS ENUM (
    'GLM', 'GLBA', 'GLBM', 'GBA', 'GBM',
    'GCBA', 'GCBM', 'GPr', 'GCPr', 'SH',
    'SD', 'SDź', 'SCDź', 'SLRt', 'SRt',
    'SCRt', 'SRmed', 'SRw', 'SLRw', 'SRwys',
    'SRchem', 'SCRchem', 'SLRchem', 'SRp', 'SKn',
    'SCKn', 'SPgaz', 'SW', 'SDł', 'SLOp',
    'SCKw', 'SLRr'
);

DROP TYPE IF EXISTS vehicle_offroad_capability CASCADE;
CREATE TYPE vehicle_offroad_capability AS ENUM (
    'URBAN', 'CROSSROAD', 'OFFROAD'
);

-- TABLES

CREATE TABLE IF NOT EXISTS raw_report (
                                          id SERIAL PRIMARY KEY,
                                          report_time TIMESTAMP NOT NULL,
                                          location TEXT NOT NULL,
                                          description TEXT NOT null
);

CREATE TABLE IF NOT EXISTS processed_report (
                                                id SERIAL PRIMARY KEY,
                                                casualty_quantity_type casualty_quantity_type NOT NULL,
                                                raw_report_id INT REFERENCES raw_report(id)
    );

CREATE TABLE IF NOT EXISTS processed_report_incident_types (
                                                               report_id INT REFERENCES processed_report(id) ON DELETE CASCADE,
    incident_type incident_type NOT NULL,
    PRIMARY KEY (report_id, incident_type)
    );

CREATE TABLE IF NOT EXISTS unit (
                                    id SERIAL PRIMARY KEY,
                                    name TEXT NOT NULL,
                                    location TEXT NOT NULL
);

CREATE TABLE IF NOT EXISTS firefighter (
                                           id SERIAL PRIMARY KEY,
                                           unit_id INT REFERENCES unit(id) ON DELETE CASCADE
    );

CREATE TABLE IF NOT EXISTS firefighter_training_types (
                                                          firefighter_id INT REFERENCES firefighter(id) ON DELETE CASCADE,
    training_type firefighter_training_type NOT NULL,
    PRIMARY KEY (firefighter_id, training_type)
    );

CREATE TABLE IF NOT EXISTS vehicle (
                                       id SERIAL PRIMARY KEY,
                                       unit_id INT REFERENCES unit(id) ON DELETE CASCADE,
    type vehicle_type NOT NULL,
    offroad_capability vehicle_offroad_capability NOT NULL
    );

CREATE TABLE IF NOT EXISTS incident (
                                        id SERIAL PRIMARY KEY,
                                        is_false_alarm BOOLEAN NOT NULL DEFAULT false,
                                        processed_report_id INT REFERENCES processed_report(id) ON DELETE CASCADE
    );

-- https://softwareengineering.stackexchange.com/questions/45111/should-i-use-multiple-column-primary-keys-or-add-a-new-column
CREATE TABLE IF NOT EXISTS incident_deployment (
                                                   id SERIAL PRIMARY KEY,
                                                   incident_id INT REFERENCES incident(id) ON DELETE CASCADE,
    unit_id INT REFERENCES unit(id) ON DELETE CASCADE,
    alert_time TIMESTAMP NOT NULL,
    UNIQUE (incident_id, unit_id)
    );

CREATE TABLE IF NOT EXISTS incident_deployment_vehicles (
                                                            id SERIAL PRIMARY KEY,
                                                            incident_deployment_id INT REFERENCES incident_deployment(id) ON DELETE CASCADE,
    vehicle_id INT REFERENCES vehicle(id),
    departure_time TIMESTAMP,
    arrival_time TIMESTAMP,
    UNIQUE (incident_deployment_id, vehicle_id)
    );

CREATE TABLE IF NOT EXISTS incident_deployment_vehicle_firefighters (
                                                                        incident_deployment_vehicle_id INT REFERENCES incident_deployment_vehicles(id) ON DELETE CASCADE,
    firefighter_id INT REFERENCES firefighter(id),
    PRIMARY KEY (incident_deployment_vehicle_id, firefighter_id) -- Do rozważenia czy pasuje nam primary key jako dwie kolumny, czy chcemy mieć je unique i osobny sztuczny primary key typu serial
    );
