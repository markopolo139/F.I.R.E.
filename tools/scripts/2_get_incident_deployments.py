import pandas as pd
import requests
import json
import time
import datetime
import random
import os

# --- KONFIGURACJA ---
API_URL = "http://localhost:8080/api/recommend"

# Ścieżki do plików
INPUT_FILE = 'data/1_2_generated_reports.csv'
OUTPUT_FILE = 'data/2_3_recommendation_results.jsonl'

def run_simulation():
    # 1. Wczytaj dane wejściowe
    if not os.path.exists(INPUT_FILE):
        print(f"BŁĄD: Nie znaleziono pliku {INPUT_FILE}")
        return

    try:
        df = pd.read_csv(INPUT_FILE, encoding='utf-8-sig')
    except Exception as e:
        print(f"Błąd odczytu CSV: {e}")
        return

    # ---------------------------------------------------------
    # LOGIKA WZNAWIANIA (RESUME)
    # ---------------------------------------------------------
    processed_ids = set()

    # Sprawdzamy, czy plik wyjściowy już istnieje
    if os.path.exists(OUTPUT_FILE):
        print(f"Plik {OUTPUT_FILE} istnieje. Sprawdzam postęp...")
        try:
            with open(OUTPUT_FILE, 'r', encoding='utf-8') as f:
                for line in f:
                    line = line.strip()
                    if not line: continue # Pomiń puste linie

                    try:
                        entry = json.loads(line)
                        # Zbieramy ID, które już zostały przetworzone
                        if 'id' in entry:
                            processed_ids.add(entry['id'])
                    except json.JSONDecodeError:
                        pass # Ignorujemy uszkodzone linie

            print(f"Znaleziono {len(processed_ids)} już przetworzonych rekordów. Zostaną one pominięte.")
        except Exception as e:
            print(f"Ostrzeżenie przy odczycie pliku wynikowego: {e}. Zaczynam od zera.")
    else:
        print("Tworzę nowy plik wyników.")

    # ---------------------------------------------------------

    total_records = len(df)
    remaining_records = total_records - len(processed_ids)
    print(f"Start symulacji. Pozostało do przetworzenia: {remaining_records} z {total_records}.")

    # Otwieramy plik w trybie 'a' (append), żeby dopisywać wyniki
    with open(OUTPUT_FILE, 'a', encoding='utf-8') as f_out:

        # 2. Pętla wysyłająca
        for index, row in df.iterrows():

            # --- SKIP CHECK ---
            # Jeśli to ID jest już w zestawie przetworzonych, pomiń
            if index in processed_ids:
                continue
            # ------------------

            # --- Przygotowanie danych ---
            payload = {
                "reportTime": datetime.datetime.now().isoformat(),
                "location": row['address'],
                "description": row['description']
            }

            # Obiekt do zapisu logu
            log_entry = {
                "id": index,
                "sent_at": datetime.datetime.now().isoformat(),
                "input": payload,
                "status": "PENDING",
                "response": None,
                "duration_seconds": 0
            }

            start_time = time.time()

            # --- Strzał do API ---
            try:
                # TIMEOUT=60s: Czeka MAKSYMALNIE 60s. Jak serwer odpowie po 2s, to leci dalej po 2s.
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
                    print(f"[{index+1}/{total_records}] BŁĄD {response.status_code} - {response.text}")

            except requests.exceptions.Timeout:
                log_entry["status"] = "TIMEOUT"
                print(f"[{index+1}/{total_records}] TIMEOUT (Serwer nie odpowiedział w 60s)")

            except requests.exceptions.ConnectionError:
                log_entry["status"] = "CONNECTION_ERROR"
                print(f"[{index+1}/{total_records}] Błąd połączenia")

                # Zabezpieczenie przed pętlą błędów, gdy serwer padnie
                # Sprawdzamy czy to nie jest jednorazowy błąd
                time.sleep(5)

            except Exception as e:
                log_entry["status"] = "EXCEPTION"
                log_entry["error_msg"] = str(e)
                print(f"[{index+1}/{total_records}] Wyjątek: {e}")

            # --- Zapis wyniku do pliku ---
            f_out.write(json.dumps(log_entry, ensure_ascii=False) + "\n")
            f_out.flush() # Ważne przy przerywaniu (Ctrl+C)

            # Oddech dla serwera
            time.sleep(1)

    print("--- KONIEC SYMULACJI ---")

if __name__ == "__main__":
    run_simulation()