import pandas as pd
import requests
import json
import time
import datetime
import random
import os

API_URL = "http://localhost:8080/api/recommend"

INPUT_FILE = 'data/1_2_generated_reports.csv'
OUTPUT_FILE = 'data/2_3_recommendation_results.jsonl'

def run_simulation():
    if not os.path.exists(INPUT_FILE):
        print(f"ERROR: File {INPUT_FILE} not found")
        return

    try:
        df = pd.read_csv(INPUT_FILE, encoding='utf-8-sig')
    except Exception as e:
        print(f"CSV read error: {e}")
        return

    processed_ids = set()

    if os.path.exists(OUTPUT_FILE):
        print(f"File {OUTPUT_FILE} exists. Checking progress...")
        try:
            with open(OUTPUT_FILE, 'r', encoding='utf-8') as f:
                for line in f:
                    line = line.strip()
                    if not line: continue

                    try:
                        entry = json.loads(line)
                        if 'id' in entry:
                            processed_ids.add(entry['id'])
                    except json.JSONDecodeError:
                        pass

            print(f"Found {len(processed_ids)} processed records. Skipping them.")
        except Exception as e:
            print(f"Warning reading output file: {e}. Starting from scratch.")
    else:
        print("Creating new result file.")

    total_records = len(df)
    remaining_records = total_records - len(processed_ids)
    print(f"Starting simulation. Remaining records: {remaining_records} of {total_records}.")

    with open(OUTPUT_FILE, 'a', encoding='utf-8') as f_out:

        for index, row in df.iterrows():

            if index in processed_ids:
                continue

            payload = {
                "reportTime": datetime.datetime.now().isoformat(),
                "location": row['address'],
                "description": row['description']
            }

            log_entry = {
                "id": index,
                "sent_at": datetime.datetime.now().isoformat(),
                "input": payload,
                "status": "PENDING",
                "response": None,
                "duration_seconds": 0
            }

            start_time = time.time()

            try:
                response = requests.post(API_URL, json=payload, headers={'Content-Type': 'application/json'}, timeout=60)

                duration = time.time() - start_time
                log_entry["duration_seconds"] = round(duration, 2)

                if response.status_code == 200:
                    log_entry["status"] = "SUCCESS"
                    log_entry["response"] = response.json()
                    print(f"[{index+1}/{total_records}] OK ({duration:.2f}s) - {row['address'][:30]}...")
                else:
                    log_entry["status"] = f"HTTP_ERROR_{response.status_code}"
                    log_entry["error_msg"] = response.text
                    print(f"[{index+1}/{total_records}] ERROR {response.status_code} - {response.text}")

            except requests.exceptions.Timeout:
                log_entry["status"] = "TIMEOUT"
                print(f"[{index+1}/{total_records}] TIMEOUT (Server did not respond in time)")

            except requests.exceptions.ConnectionError:
                log_entry["status"] = "CONNECTION_ERROR"
                print(f"[{index+1}/{total_records}] Connection error")

                time.sleep(5)

            except Exception as e:
                log_entry["status"] = "EXCEPTION"
                log_entry["error_msg"] = str(e)
                print(f"[{index+1}/{total_records}] Exception: {e}")

            f_out.write(json.dumps(log_entry, ensure_ascii=False) + "\n")
            f_out.flush()

            time.sleep(1)

    print("--- SIMULATION FINISHED ---")

if __name__ == "__main__":
    run_simulation()