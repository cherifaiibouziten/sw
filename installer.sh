#!/usr/bin/env bash
# Installe Java 8 + GlassFish 5, compile et déploie les services (Codespaces).
set -e
cd "$(dirname "$0")"
ICI="$PWD"

sudo apt-get update || true
sudo apt-get install -y openjdk-8-jdk-headless maven php-cli php-soap unzip curl
python3 -m pip install -q zeep || python3 -m pip install -q --break-system-packages zeep

export JAVA_HOME=/usr/lib/jvm/java-8-openjdk-amd64
export PATH="$JAVA_HOME/bin:$PATH"
export AS_JAVA="$JAVA_HOME"

if [ ! -d "$HOME/glassfish5" ]; then
  curl -fL -o /tmp/glassfish.zip \
    https://repo1.maven.org/maven2/org/glassfish/main/distributions/glassfish/5.0/glassfish-5.0.zip
  unzip -q /tmp/glassfish.zip -d "$HOME"
fi
ASADMIN="$HOME/glassfish5/bin/asadmin"
"$ASADMIN" list-domains | grep -q "domain1 running" || "$ASADMIN" start-domain domain1

for p in CreationCalculWS WebServiceRest ClientCalculWS ClientREST TP3_CalculWSDL; do
  echo "=== Compilation de $p"
  (cd "$ICI/NetBeansProjects/$p" && mvn -q clean package)
done

"$ASADMIN" deploy --force=true --name CalculWS NetBeansProjects/CreationCalculWS/target/CalculWS.jar
"$ASADMIN" deploy --force=true --name WebServiceRest NetBeansProjects/WebServiceRest/target/WebServiceRest.war
"$ASADMIN" list-applications
echo
echo "Terminé. Lance maintenant : bash tester.sh"
