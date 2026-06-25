FROM tomcat:9-jdk17-corretto

ARG APP_PORT
ARG APP_NAME

ENV APP_PORT=${APP_PORT}
ENV APP_NAME=${APP_NAME}

COPY src/main/resources/application.properties /usr/local/tomcat/conf/application.properties

COPY scripts/docker-entry-point.sh /opt/tomcat/conf/docker-entry-point.sh

RUN chmod +x /opt/tomcat/conf/docker-entry-point.sh

COPY /target/${APP_NAME}.war /usr/local/tomcat/webapps/ROOT.war

EXPOSE ${APP_PORT}
EXPOSE 5005

ENTRYPOINT ["/opt/tomcat/conf/docker-entry-point.sh"]
