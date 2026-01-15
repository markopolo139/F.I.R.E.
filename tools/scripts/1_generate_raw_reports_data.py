import pandas as pd
import json
from itertools import cycle

with open('data/0_1_descriptions.json', 'r', encoding='utf-8') as f:
    descriptions_data = json.load(f)

streets_df = pd.read_csv('data/0_1_streets.csv', encoding='utf-8')

descriptions_list = [item['opis'] for item in descriptions_data]
desc_cycle = cycle(descriptions_list)

def create_address(row):
    street = str(row['Street Name']).strip()
    city = str(row['City']).strip()
    gmina = str(row['Gmina']).strip()
    return f"ul. {street}, {city}, {gmina}"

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

final_df.to_csv('data/1_2_generated_reports.csv', index=False, encoding='utf-8-sig')

print("Done. File saved: 1_2_generated_reports.csv")
print(final_df.head())