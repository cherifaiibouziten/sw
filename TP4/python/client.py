"""TP4 : client Python avec la bibliothèque zeep (pip3 install zeep)."""
from zeep import Client

WSDL = "http://localhost:8080/CalculWS/CalculWS?wsdl"

client = Client(WSDL)
print("addition(2, 3) =", client.service.addition(a=2, b=3))
print("soustraction(10, 4) =", client.service.soustraction(a=10, b=4))
