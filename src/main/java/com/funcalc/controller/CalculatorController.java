package com.funcalc.controller;

import com.funcalc.service.CalculatorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CalculatorController {

    private final CalculatorService calculatorService;

    public CalculatorController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/calculate")
    public String calculate(@RequestParam("expression") String expression, Model model) {
        // Schritt 1: Ladeseite zeigen (Fake-Verbindungaufbau)
        model.addAttribute("expression", expression);
        return "loading";
    }

    @PostMapping("/show-payment")
    public String showPayment(@RequestParam("expression") String expression, Model model) {
        // Schritt 2: Die eigentliche Bezahlseite
        model.addAttribute("expression", expression);
        return "payment";
    }

    @PostMapping("/pay")
    public String pay(@RequestParam("expression") String expression,
                      @RequestParam("paymentMethod") String paymentMethod,
                      Model model) {
        // Schritt 3: Fake "Verarbeitung" der Zahlung
        model.addAttribute("expression", expression);
        model.addAttribute("paymentMethod", paymentMethod);
        return "processing";
    }

    @PostMapping("/complete-payment")
    public String completePayment(@RequestParam("expression") String expression,
                      @RequestParam("paymentMethod") String paymentMethod,
                      Model model) {
        
        // Schritt 4: Ergebnis berechnen und anzeigen
        String result = calculatorService.evaluate(expression);
        
        model.addAttribute("result", result);
        model.addAttribute("expression", expression);
        model.addAttribute("paymentMethod", paymentMethod);
        
        return "result";
    }
}
