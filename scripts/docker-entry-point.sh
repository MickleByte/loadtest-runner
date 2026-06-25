#!/bin/sh

# wait for DB to startup
sleep 20

echo "JAVA_OPTS: $JAVA_OPTS"

# Start Tomcat
exec /usr/local/tomcat/bin/catalina.sh run $JAVA_OPTS