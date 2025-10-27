package br.com.tp1.imc.classifier.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "calculator", url = "http://localhost:8081")
public interface IMCCalculatorClient {

    @GetMapping("/calculator")
    double calculateIMC(@RequestParam("height") double height, @RequestParam("weight") double weight);
}
