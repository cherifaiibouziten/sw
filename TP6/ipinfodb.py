"""TP6, activité 1 : IPInfoDB (bibliothèque standard uniquement).
Usage : python3 ipinfodb.py <cle> [ip] [xml|json]"""
import sys
from urllib.parse import urlencode
from urllib.request import urlopen

if len(sys.argv) < 2:
    sys.exit(__doc__)

parametres = {
    "key": sys.argv[1],
    "ip": sys.argv[2] if len(sys.argv) > 2 else "193.55.95.1",
    "format": sys.argv[3] if len(sys.argv) > 3 else "json",
}
url = "http://api.ipinfodb.com/v3/ip-city/?" + urlencode(parametres)

with urlopen(url, timeout=10) as reponse:
    print(reponse.read().decode("utf-8"))
