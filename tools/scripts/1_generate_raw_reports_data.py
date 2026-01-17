import pandas as pd
import json
import os
from itertools import cycle

DESCRIPTIONS_FILE = 'data/0_1_descriptions.json'
STREETS_FILE = 'data/0_1_streets.csv'
OUTPUT_FILE = 'data/1_2_generated_reports.csv'

SHUFFLE_DATA = True

def create_address(row):
    street = str(row['Street Name']).strip()
    city = str(row['City']).strip()
    gmina = str(row['Gmina']).strip()
    return f"ul. {street}, {city}, {gmina}"

def main():
    if not os.path.exists(DESCRIPTIONS_FILE):
        print(f"ERROR: File {DESCRIPTIONS_FILE} not found")
        return

    if not os.path.exists(STREETS_FILE):
        print(f"ERROR: File {STREETS_FILE} not found")
        return

    try:
        with open(DESCRIPTIONS_FILE, 'r', encoding='utf-8') as f:
            descriptions_data = json.load(f)
    except Exception as e:
        print(f"Error loading JSON: {e}")
        return

    try:
        streets_df = pd.read_csv(STREETS_FILE, encoding='utf-8')
    except Exception as e:
        print(f"Error loading CSV: {e}")
        return

    descriptions_list = [item['opis'] for item in descriptions_data]
    desc_cycle = cycle(descriptions_list)

    target_count = 1000
    streets_subset = streets_df.iloc[:target_count].copy()

    result_data = []

    for index, row in streets_subset.iterrows():
        description = next(desc_cycle)
        address_str = create_address(row)

        result_data.append({
            'address': address_str,
            'description': description
        })

    final_df = pd.DataFrame(result_data)

    if SHUFFLE_DATA:
        print("Shuffling data...")
        final_df = final_df.sample(frac=1).reset_index(drop=True)

    final_df.to_csv(OUTPUT_FILE, index=False, encoding='utf-8-sig')

    print(f"Done. File saved: {OUTPUT_FILE}")
    print(final_df.head())

if __name__ == "__main__":
    main()