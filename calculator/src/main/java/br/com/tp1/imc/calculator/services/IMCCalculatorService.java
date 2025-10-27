package br.com.tp1.imc.calculator.services;

import org.springframework.stereotype.Service;

@Service
public class IMCCalculatorService {
    public double calculateIMC(double height, double weight) {
        return weight / (height * height);
    }
}
