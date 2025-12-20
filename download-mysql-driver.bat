@echo off
echo Downloading MySQL JDBC Driver...
curl -L -o "libs/mysql-connector-j-8.0.33.jar" "https://repo1.maven.org/maven2/com/mysql/mysql-connector-j/8.0.33/mysql-connector-j-8.0.33.jar"
echo MySQL JDBC Driver downloaded successfully!
pause