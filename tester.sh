#!/usr/bin/env bash
# Exécute les tests des TP2 à TP6 (après installer.sh).
cd "$(dirname "$0")"
export JAVA_HOME=/usr/lib/jvm/java-8-openjdk-amd64
J="$JAVA_HOME/bin/java"
P=NetBeansProjects
REST=http://localhost:8080/WebServiceRest/webresources
titre() { printf '\n========== %s ==========\n' "$1"; }

titre "TP2 : somme(5, 7)"
curl -s http://localhost:8080/CalculWS/CalculWS \
  -H 'Content-Type: text/xml; charset=utf-8' -H 'SOAPAction: ""' \
  -d '<S:Envelope xmlns:S="http://schemas.xmlsoap.org/soap/envelope/"><S:Body><ns2:somme xmlns:ns2="http://calcul.me.org/"><a>5</a><b>7</b></ns2:somme></S:Body></S:Envelope>'
echo

titre "TP3 : service créé à partir du WSDL"
"$J" -cp $P/TP3_CalculWSDL/target/classes org.me.tp3.Serveur &
SERVEUR=$!
sleep 5
python3 TP3/lire_wsdl.py "http://localhost:8089/OperationsWS?wsdl"
kill $SERVEUR

titre "TP4 : client Java"
"$J" -cp $P/ClientCalculWS/target/classes org.me.client.ClientConsole
titre "TP4 : client PHP"
/usr/bin/php TP4/php/client.php
titre "TP4 : client Python"
python3 TP4/python/client.py

titre "TP5 : REST"
for u in Mypath Mypath/xml "Mypath/produit?a=6&b=7" Mypath/produit Mypath/produit/6/7 \
         Mypath/param "calcul/addition?a=5&b=7" "calcul/multiplication?a=2.5&b=4"; do
  printf '\nGET %s\n' "$u"
  curl -s "$REST/$u"; echo
done
printf '\nProduit en JSON\n'
curl -s -H 'Accept: application/json' "$REST/Mypath/produit?a=6&b=7"; echo
printf '\nWADL\n'
curl -s "$REST/application.wadl"; echo

titre "TP6 : client REST Java"
(cd $P/ClientREST && mvn -q compile exec:java -Dexec.mainClass=org.me.clientrest.ClientEtats)
