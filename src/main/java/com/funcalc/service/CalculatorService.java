package com.funcalc.service;

import org.springframework.stereotype.Service;

@Service
public class CalculatorService {

    public String evaluate(String expression) {
        try {
            // Entferne Leerzeichen
            expression = expression.replaceAll("\\s+", "");
            
            // Sehr einfacher Parser für zwei Zahlen und einen Operator (+, -, *, /)
            // Für eine echte App würde man hier eine Library wie exp4j nutzen.
            if (expression.contains("+")) {
                String[] parts = expression.split("\\+");
                return String.valueOf(Double.parseDouble(parts[0]) + Double.parseDouble(parts[1]));
            } else if (expression.contains("-")) {
                // Vorsicht bei negativen Zahlen am Anfang, hier vereinfacht
                int operatorIndex = expression.lastIndexOf("-");
                double op1 = Double.parseDouble(expression.substring(0, operatorIndex));
                double op2 = Double.parseDouble(expression.substring(operatorIndex + 1));
                return String.valueOf(op1 - op2);
            } else if (expression.contains("*")) {
                String[] parts = expression.split("\\*");
                return String.valueOf(Double.parseDouble(parts[0]) * Double.parseDouble(parts[1]));
            } else if (expression.contains("/")) {
                String[] parts = expression.split("/");
                double divisor = Double.parseDouble(parts[1]);
                if (divisor == 0) return "Fehler: Division durch Null";
                return String.valueOf(Double.parseDouble(parts[0]) / divisor);
            } else {
                return "Ungültige Operation";
            }
        } catch (Exception e) {
            return "Fehler bei der Berechnung: " + expression;
        }
    }
}
