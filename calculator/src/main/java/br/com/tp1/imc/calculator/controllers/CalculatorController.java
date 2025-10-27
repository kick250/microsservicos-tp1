package br.com.tp1.imc.calculator.controllers;

import br.com.tp1.imc.calculator.services.IMCCalculatorService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/calculator")
@AllArgsConstructor
public class CalculatorController {
    private final IMCCalculatorService imcCalculatorService;

    @GetMapping
    public ResponseEntity<?> calculator(
            @RequestParam(name="height", required=false) Double height,
            @RequestParam(name="weight", required=false) Double weight
    ) {
        if (height == null) return ResponseEntity.badRequest().body("A altura(height) é obrigatória.");
        if (weight == null) return ResponseEntity.badRequest().body("O peso(weight) é obrigatório.");

        Double imc = imcCalculatorService.calculateIMC(height, weight);
        return ResponseEntity.ok(imc);
    }
}
