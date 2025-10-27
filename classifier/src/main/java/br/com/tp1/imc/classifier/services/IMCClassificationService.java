package br.com.tp1.imc.classifier.services;

import br.com.tp1.imc.classifier.clients.IMCCalculatorClient;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@AllArgsConstructor
public class IMCClassificationService {
    private final IMCCalculatorClient imcCalculatorClient;

    public Map<String, Object> classify(double height, double weight) {
        double imc = imcCalculatorClient.calculateIMC(height, weight);
        String classification = getClassification(imc);

        return Map.of(
                "weight", weight,
                "height", height,
                "imc", imc,
                "classification", classification
        );
    }

    private String getClassification(double imc) {
        if (imc < 18.5) return "Abaixo do peso";
        if (imc < 25.0) return "Peso normal";
        if (imc < 30.0) return "Sobrepeso";

        return "Obesidade";
    }
}
