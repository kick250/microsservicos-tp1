package br.com.tp1.imc.classifier.controllers;

import br.com.tp1.imc.classifier.responses.ClassificationResponse;
import br.com.tp1.imc.classifier.services.IMCClassificationService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/classification")
@AllArgsConstructor
public class ClassificationController {
    private final IMCClassificationService imcClassificationService;

    @GetMapping
    public ResponseEntity<?> classify(
            @RequestParam(name="height", required=false) Double height,
            @RequestParam(name="weight", required=false) Double weight
    ) {
        if (height == null) return ResponseEntity.badRequest().body("A altura(height) é obrigatória.");
        if (weight == null) return ResponseEntity.badRequest().body("O peso(weight) é obrigatório.");

        return ResponseEntity.ok(new ClassificationResponse(imcClassificationService.classify(height, weight)));
    }
}
