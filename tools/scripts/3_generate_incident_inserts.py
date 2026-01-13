import json
import random
import re
from datetime import datetime, timedelta
import os

# --- KONFIGURACJA PLIKÓW ---
INPUT_JSONL = 'data/2_3_recommendation_results.jsonl'
INPUT_SQL_STRUCTURE = 'data/0_3_data.sql'  # Twój plik źródłowy z insertami units/vehicles
OUTPUT_SQL = 'generated_inserts.sql'

# --- KONFIGURACJA CZASU (w sekundach) ---
DEP_MIN = 120   # 2 minuty
DEP_MODE = 270  # 4.5 minuty
DEP_MAX = 600   # 10 minut
ETA_VARIANCE = 0.1 # +/- 10%

def parse_sql_structure(filename):
    unit_map = {}
    vehicle_map = {}

    if not os.path.exists(filename):
        print(f"BŁĄD: Nie znaleziono pliku {filename}")
        return {}, {}

    try:
        with open(filename, 'r', encoding='utf-8') as f:
            content = f.read()

        # 1. Parsowanie Units
        unit_pattern = re.compile(r"\((\d+),\s*'([^']+)'")
        for match in unit_pattern.finditer(content):
            u_id = int(match.group(1))
            u_name = match.group(2)
            unit_map[u_name] = u_id

        # 2. Parsowanie Vehicles
        vehicle_pattern = re.compile(r"\((\d+),\s*'.*?',\s*'.*?',\s*(\d+)\)")
        for match in vehicle_pattern.finditer(content):
            v_id = int(match.group(1))
            u_id = int(match.group(2))
            if u_id not in vehicle_map:
                vehicle_map[u_id] = []
            vehicle_map[u_id].append(v_id)

        print(f"Załadowano strukturę: {len(unit_map)} jednostek, {sum(len(v) for v in vehicle_map.values())} pojazdów.")
        return unit_map, vehicle_map

    except Exception as e:
        print(f"Błąd parsowania SQL: {e}")
        return {}, {}

def generate_random_departure_delay():
    return int(random.triangular(DEP_MIN, DEP_MODE, DEP_MAX))

def generate_arrival_time(departure_time, base_eta_seconds):
    noise_multiplier = random.uniform(1.0 - ETA_VARIANCE, 1.0 + ETA_VARIANCE)
    real_travel_time = int(base_eta_seconds * noise_multiplier)
    return departure_time + timedelta(seconds=real_travel_time)

def main():
    unit_name_to_id, unit_id_to_vehicles = parse_sql_structure(INPUT_SQL_STRUCTURE)

    if not unit_name_to_id:
        print("Brak mapowania jednostek. Upewnij się, że plik data.sql zawiera INSERT INTO unit...")
        return

    # UWAGA: Jeśli w bazie masz już dane, zmień te liczniki na wyższe (np. 1000)
    incident_id_counter = 1
    deployment_id_counter = 1
    deployment_vehicle_id_counter = 1

    sql_statements = []

    if not os.path.exists(INPUT_JSONL):
        print(f"Brak pliku {INPUT_JSONL}")
        return

    try:
        with open(INPUT_JSONL, 'r', encoding='utf-8') as f_in:
            for line in f_in:
                if not line.strip(): continue

                try:
                    entry = json.loads(line)
                except json.JSONDecodeError:
                    continue

                if entry.get('status') != 'SUCCESS':
                    continue

                # 1. INCIDENT
                try:
                    alert_time_str = entry['sent_at']
                    alert_time = datetime.fromisoformat(alert_time_str)
                except ValueError:
                    alert_time_str = entry['sent_at'].split('.')[0]
                    alert_time = datetime.strptime(alert_time_str, "%Y-%m-%dT%H:%M:%S")

                sql_statements.append(
                    f"INSERT INTO incident (id, is_false_alarm) VALUES ({incident_id_counter}, false);"
                )

                current_incident_id = incident_id_counter
                incident_id_counter += 1

                # 2. INCIDENT DEPLOYMENT
                response_units = entry.get('response', [])
                if not response_units: continue

                num_units_to_deploy = random.randint(1, len(response_units))
                deployed_units_data = random.sample(response_units, num_units_to_deploy)

                for unit_data in deployed_units_data:
                    u_name = unit_data['unit']['name']
                    u_id = unit_name_to_id.get(u_name)

                    if not u_id:
                        continue

                    sql_statements.append(
                        f"INSERT INTO incident_deployment (id, incident_id, unit_id, alert_time) "
                        f"VALUES ({deployment_id_counter}, {current_incident_id}, {u_id}, '{alert_time}');"
                    )

                    current_deployment_id = deployment_id_counter
                    deployment_id_counter += 1

                    # 3. INCIDENT DEPLOYMENT VEHICLES (TUTAJ ZMIANA NAZWY TABELI)
                    available_vehicles = unit_id_to_vehicles.get(u_id, [])

                    if available_vehicles:
                        num_vehicles_to_deploy = random.randint(1, len(available_vehicles))
                        deployed_vehicles = random.sample(available_vehicles, num_vehicles_to_deploy)

                        for v_id in deployed_vehicles:
                            dep_delay = generate_random_departure_delay()
                            departure_time = alert_time + timedelta(seconds=dep_delay)

                            base_eta = unit_data['estimatedTravelDurationInSeconds']
                            arrival_time = generate_arrival_time(departure_time, base_eta)

                            # --- POPRAWKA: incident_deployment_vehicles ---
                            sql_statements.append(
                                f"INSERT INTO incident_deployment_vehicles (id, incident_deployment_id, vehicle_id, arrival_time, departure_time) "
                                f"VALUES ({deployment_vehicle_id_counter}, {current_deployment_id}, {v_id}, '{arrival_time}', '{departure_time}');"
                            )
                            deployment_vehicle_id_counter += 1

        with open(OUTPUT_SQL, 'w', encoding='utf-8') as f_out:
            f_out.write("-- Wygenerowane dane testowe (poprawiona nazwa tabeli)\n")
            f_out.write("\n".join(sql_statements))

        print(f"SUKCES! Wygenerowano {len(sql_statements)} zapytań SQL w pliku {OUTPUT_SQL}")

    except Exception as e:
        print(f"Wystąpił błąd: {e}")

if __name__ == "__main__":
    main()