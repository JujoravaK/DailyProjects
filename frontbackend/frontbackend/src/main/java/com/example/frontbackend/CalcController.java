package com.example.frontbackend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class CalcController {
    @GetMapping("/calc/add/{num1}/{num2}")
    public Map<String,Object> add(@PathVariable int num1, @PathVariable int num2){
        return Map.of("operation","addition","result",num1+num2);

    }
    @GetMapping("/calc/sin/{num3}")
    public String sin(@PathVariable double num3){
        return String.format("%.2f",Math.sin(Math.toRadians(num3))) ;
    }
    @GetMapping("/calc/cos/{num4}")
    public String cos(@PathVariable double num4) {
        return String.format("%.2f", Math.cos(Math.toRadians(num4)));
    }
    @GetMapping("/calc/log/{num5}")
    public String log(@PathVariable double num5){
        return String.format("%.2f",Math.log10(num5));
    }
    @GetMapping("/calc/spiral/{matrix}")
    public String spiral(@PathVariable String matrix) {
        return "Received: " + matrix;
    }

}
