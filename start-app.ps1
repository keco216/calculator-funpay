$ErrorActionPreference = "Stop"

Write-Host "=== Fun Calculator Starter ==="
Write-Host "Prüfe Umgebung..."

# Java Pfad definieren (dein Pfad)
$JAVA_HOME = "C:\Users\kevin.colic\Downloads\java-1.8.0-openjdk-1.8.0.392-1.b08.redhat.windows.x86_64"
$JAVA_EXE = "$JAVA_HOME\bin\java.exe"

if (-not (Test-Path $JAVA_EXE)) {
    Write-Error "Java wurde nicht unter $JAVA_EXE gefunden. Bitte Pfad prüfen."
    exit 1
}

$env:JAVA_HOME = $JAVA_HOME
$env:Path = "$JAVA_HOME\bin;$env:Path"

Write-Host "Java gefunden: $($JAVA_EXE)"

# Maven Check
$MAVEN_URL = "https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/3.9.6/apache-maven-3.9.6-bin.zip"
$MAVEN_DIR = "$PSScriptRoot\.maven_tmp"
$MAVEN_BIN = "$MAVEN_DIR\apache-maven-3.9.6\bin\mvn.cmd"

if (-not (Test-Path $MAVEN_BIN)) {
    Write-Host "Maven nicht gefunden. Lade Maven herunter..."
    if (-not (Test-Path $MAVEN_DIR)) { New-Item -ItemType Directory -Force -Path $MAVEN_DIR | Out-Null }
    
    $ZipPath = "$MAVEN_DIR\maven.zip"
    Invoke-WebRequest -Uri $MAVEN_URL -OutFile $ZipPath
    
    Write-Host "Entpacke Maven..."
    Expand-Archive -Path $ZipPath -DestinationPath $MAVEN_DIR -Force
    Remove-Item $ZipPath
}

Write-Host "Starte Spring Boot App (ohne SSL Check)..."
# Wir zwingen Maven, die pom.xml im Skript-Ordner zu nutzen
$ProjectDir = $PSScriptRoot
& $MAVEN_BIN -f "$ProjectDir\pom.xml" spring-boot:run "-Dmaven.wagon.http.ssl.insecure=true" "-Dmaven.wagon.http.ssl.allowall=true" "-Dmaven.wagon.http.ssl.ignore.validity.dates=true"
