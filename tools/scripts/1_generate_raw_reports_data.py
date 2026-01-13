import pandas as pd
import json
from itertools import cycle

# 1. Wczytanie danych ze sztywnym ustawieniem kodowania UTF-8
# To kluczowe, aby poprawnie odczytać polskie znaki z pliku wejściowego
with open('data/0_1_descriptions.json', 'r', encoding='utf-8') as f:
    descriptions_data = json.load(f)

# Dla CSV też wymuszamy utf-8 (choć pandas często domyśla się sam, warto być pewnym)
streets_df = pd.read_csv('data/0_1_streets.csv', encoding='utf-8')

# 2. Przygotowanie generatora opisów
descriptions_list = [item['opis'] for item in descriptions_data]
desc_cycle = cycle(descriptions_list)

# 3. Przygotowanie formatu adresu
def create_address(row):
    street = str(row['Street Name']).strip()
    city = str(row['City']).strip()
    gmina = str(row['Gmina']).strip()
    return f"ul. {street}, {city}, {gmina}"

# 4. Generowanie zestawu danych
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

# 5. Zapis z 'utf-8-sig', żeby Excel poprawnie widział polskie znaki
final_df.to_csv('data/1_2_generated_reports.csv', index=False, encoding='utf-8-sig')

print("Gotowe. Zapisano plik: 1_2_generated_reports.csv")
print(final_df.head())