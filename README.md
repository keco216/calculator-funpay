# 💰 Fun Calculator - The World's First Pay-Per-Calculation Service

Ein humorvolles Java Spring Boot Projekt: Ein **Taschenrechner mit Fake-Paywall**, der für jede Berechnung 0,99€ verlangt (natürlich nur zum Spaß).

## 🎯 Über das Projekt

Dieses Projekt ist eine satirische Web-Anwendung, die zeigt, wie absurd es wäre, wenn man für simple Rechenoperationen bezahlen müsste. Der komplette Checkout-Flow (Zahlungsauswahl, Banktransaktion, Bestätigung) ist professionell umgesetzt – nur eben völlig unnötig für einen Taschenrechner.

## ✨ Features

### 🧮 Interaktiver Taschenrechner
- Professionelles Keypad-Design
- Unterstützt Grundrechenarten (+, -, *, /)
- Responsive UI mit modernem Glasmorphismus-Effekt

### 💳 Realistische Zahlungsseite
- **Auto-Complete Kreditkarte**: Tippe eine Ziffer ein und die komplette Kartennummer wird automatisch generiert
- Erkennung von Visa (beginnt mit 4) und Mastercard (beginnt mit 5)
- Fotorealistisches Kreditkarten-Design mit geprägten Zahlen
- Alternative Zahlungsmethoden: PayPal, Klarna, "FunPay Wallet"

### 🔄 Animierte Ladebildschirme
- **Cloud Engine**: Terminal-artiger Log mit Status-Icons (Server, Cloud, Security)
- **Bank Processing**: Sichere Transaktionsanimation mit Fortschrittsbalken
- Realistische Statusmeldungen ("Kontaktiere Bank-Server...", "2FA wird gesendet...")

### 🧾 Professionelle Erfolgsseite
- Kassenbon-Design mit gezacktem Abreißrand
- Transaktions-ID und Zeitstempel
- QR-Code für "Authentizität"
- **Interactive Canvas Background**: Partikel-Netzwerk, das auf Mausbewegung reagiert (Fintech-Style)

## 🛠️ Technologie-Stack

- **Backend**: Java 8, Spring Boot 2.7.18
- **Template Engine**: Thymeleaf
- **Frontend**: HTML5, CSS3, JavaScript (Vanilla)
- **Build Tool**: Maven
- **Icons**: FontAwesome 6.0
- **Animations**: CSS Keyframes, HTML5 Canvas API

## 📁 Projekt-Struktur

```
Fun Taschenrechner mit Pay/
├── src/
│   └── main/
│       ├── java/com/funcalc/
│       │   ├── FunCalcApplication.java          # Main Spring Boot App
│       │   ├── controller/
│       │   │   └── CalculatorController.java    # Routing & Flow-Logik
│       │   └── service/
│       │       └── CalculatorService.java       # Berechnungs-Engine
│       └── resources/
│           ├── templates/                        # Thymeleaf Templates
│           │   ├── index.html                   # Calculator Keypad
│           │   ├── loading.html                 # Cloud Engine Loading
│           │   ├── payment.html                 # Zahlungsauswahl
│           │   ├── processing.html              # Bank Processing
│           │   └── result.html                  # Erfolg + Kassenbon
│           ├── static/css/
│           │   └── style.css                    # Komplettes Styling
│           └── application.properties
├── pom.xml                                       # Maven Dependencies
├── start-app.ps1                                # Automatischer Starter (Windows)
├── ANLEITUNG.txt                                # Deutsche Anleitung
└── README.md
```

## 🚀 Installation & Start

### Voraussetzungen
- **Java 8** oder höher
- **Maven** (wird automatisch heruntergeladen, falls nicht vorhanden)

### Option 1: Automatischer Start (Windows)
```powershell
.\start-app.ps1
```
Das PowerShell-Skript lädt Maven automatisch herunter und startet die Anwendung.

### Option 2: Manueller Start
```bash
mvn clean install
mvn spring-boot:run
```

Die Anwendung läuft dann auf: **http://localhost:8080**

## 🎮 Verwendung

1. **Rechnung eingeben**: Nutze das Keypad oder die Tastatur (z.B. `50+50`)
2. **Auf `=` klicken**: Du wirst zur "Cloud Engine" weitergeleitet
3. **Zahlungsmethode wählen**: 
   - Wähle "Kreditkarte" und tippe **eine Ziffer** → Auto-Complete-Magie! 🎩✨
   - Oder wähle "FunPay Wallet" (1 Mio. € Guthaben vorinstalliert)
4. **Bezahlen**: Sichere Banktransaktion wird simuliert
5. **Ergebnis**: Kassenbon mit deinem Ergebnis + interaktiver Hintergrund

## 🎨 Screenshots

### Taschenrechner
Modernes Keypad mit Glasmorphismus-Design

### Zahlungsseite
Auto-Complete Kreditkarte mit realistischem 3D-Effekt

### Erfolgsseite
Kassenbon + Fintech-Partikel-Netzwerk im Hintergrund

## ⚠️ Disclaimer

**KEINE echte Zahlung!** Dies ist ein Spaßprojekt. Es wird nichts berechnet, keine Daten werden gespeichert, und alle Kreditkartennummern sind zufällig generiert.

## 📝 Lizenz

Dieses Projekt ist Open Source und frei verfügbar. Nutze es nach Belieben, aber erwarte keinen Support für 0,99€. 😉

## 🤝 Mitwirken

Pull Requests sind willkommen! Für größere Änderungen öffne bitte zuerst ein Issue.

## 👨‍💻 Autor

**keco216**  
[GitHub](https://github.com/keco216)

---

**Fun Fact**: Die Entwicklung dieses Taschenrechners hat länger gedauert als 1000 echte Rechnungen zu lösen. 🤦‍♂️
