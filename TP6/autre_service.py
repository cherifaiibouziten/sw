"""TP6 : autre service REST public, sans clé (Zippopotam.us). Internet requis."""
import json
from urllib.request import Request, urlopen

requete = Request("https://api.zippopotam.us/us/90210",
                  headers={"Accept": "application/json", "User-Agent": "tp6"})
with urlopen(requete, timeout=10) as reponse:
    donnees = json.load(reponse)

print("Pays :", donnees["country"])
for lieu in donnees["places"]:
    print(lieu["place name"], "-", lieu["state"], lieu["latitude"], lieu["longitude"])
