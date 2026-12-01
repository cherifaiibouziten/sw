"""Affiche l'adresse, la liaison et les opérations d'un WSDL.
Usage : python3 lire_wsdl.py <URL ou fichier WSDL>   (pip3 install zeep)"""
import sys
from zeep import Client

if len(sys.argv) != 2:
    sys.exit(__doc__)

wsdl = Client(sys.argv[1]).wsdl
for service in wsdl.services.values():
    for port in service.ports.values():
        print("Service :", service.name, "| Port :", port.name)
        print("Adresse :", port.binding_options.get("address"))
        print("Liaison :", type(port.binding).__name__)
        for nom, op in sorted(port.binding._operations.items()):
            if op.input.body is not None:
                entree = op.input.body.type.signature(schema=wsdl.types)
                sortie = op.output.body.type.signature(schema=wsdl.types)
            else:  # liaisons HTTP GET / POST
                entree = op.input.signature()
                sortie = op.output.signature()
            print(" -", nom)
            print("     entrée :", entree)
            print("     sortie :", sortie)
