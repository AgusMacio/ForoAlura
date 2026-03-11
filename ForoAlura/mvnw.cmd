@REM Apache Maven Wrapper, version 3.2.0
@IF "%__MVNW_ARG0_NAME__%"=="" (SET "MAVEN_PROJECTBASEDIR=%~dp0") ELSE (SET "MAVEN_PROJECTBASEDIR=%__MVNW_ARG0_NAME__%")
@SET MAVEN_WRAPPER_JAR=%MAVEN_PROJECTBASEDIR%\.mvn\wrapper\maven-wrapper.jar
@SET MAVEN_WRAPPER_PROPERTIES=%MAVEN_PROJECTBASEDIR%\.mvn\wrapper\maven-wrapper.properties
@FOR /F "usebackq tokens=1,2 delims==" %%A IN ("%MAVEN_WRAPPER_PROPERTIES%") DO (@IF "%%A"=="wrapperUrl" SET "WRAPPER_URL=%%B")
@IF NOT EXIST "%MAVEN_WRAPPER_JAR%" (powershell -Command "Invoke-WebRequest -Uri '%WRAPPER_URL%' -OutFile '%MAVEN_WRAPPER_JAR%'")
@IF NOT "%JAVA_HOME%"=="" (@SET "JAVA_CMD=%JAVA_HOME%\bin\java.exe") ELSE (@SET "JAVA_CMD=java.exe")
"%JAVA_CMD%" %MAVEN_OPTS% -classpath "%MAVEN_WRAPPER_JAR%" "-Dmaven.multiModuleProjectDirectory=%MAVEN_PROJECTBASEDIR%" org.apache.maven.wrapper.MavenWrapperMain %*
