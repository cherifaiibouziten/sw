<?php
// TP4 : client PHP (extension SOAP requise).
$wsdl = "http://localhost:8080/CalculWS/CalculWS?wsdl";

try {
    $service = new SoapClient($wsdl);
    // Les clés du tableau portent les noms des paramètres du service.
    $resultat = $service->addition(["a" => 2, "b" => 3]);
    echo "Le résultat est : " . $resultat->return . PHP_EOL;
} catch (SoapFault $e) {
    echo "Erreur SOAP : " . $e->getMessage() . PHP_EOL;
}
