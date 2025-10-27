package br.com.tp1.imc.classifier.responses;

import java.util.Map;

public record ClassificationResponse(
        Double weight,
        Double height,
        Double imc,
        String classification
) {
    public ClassificationResponse(Map<String, Object> classification) {
        this(
                (Double) classification.get("weight"),
                (Double) classification.get("height"),
                (Double) classification.get("imc"),
                (String) classification.get("classification")
        );
    }
}
