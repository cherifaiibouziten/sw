"""TP4, activité 2 : service SOAP public de conversion de nombres.
Nécessite Internet et zeep (pip3 install zeep)."""
from zeep import Client

WSDL = "https://www.dataaccess.com/webservicesserver/NumberConversion.wso?WSDL"

client = Client(WSDL)
nombre = int(input("Entrez un nombre entier positif : "))
print("En lettres (anglais) :", client.service.NumberToWords(ubiNum=nombre))
