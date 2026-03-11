package com.aula.aula;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/listaMetGet")
public class ListaMetGet {

    @GetMapping("/soma/{num1}/{num2}") //EX01
    public String soma(@PathVariable int num1, @PathVariable int num2) {
        return Integer.toString(num1 + num2);
    }

    @GetMapping("/subtracao") //EX02
    public double sub(@RequestParam("a") double num1, @RequestParam("b") double num2) {
        return num1 - num2;
    }

    @GetMapping("/multiplicacao/{num1}/{num2}") //EX03
    public double mult(@PathVariable double num1, @PathVariable double num2) {
        return num1 * num2;
    }

    @GetMapping("/divisao") //EX04
    public String div(@RequestParam("a") double num1, @RequestParam("b") double num2) {
        if (num2 == 0) {
            return "Erro";
        }
        return "" + (num1 / num2);
    }

    @GetMapping("/quadrado/{num}") //EX005
    public double quad(@PathVariable double num) {
        return num * num;
    }

    @GetMapping("/conversortemp") //EX006
    public double temp(@RequestParam("temp") double temp) {
        return (temp * 9 / 5) + 32;
    }

    @GetMapping("/calcularimc") //EX007
    public double calcImc(@RequestParam("p") double peso, @RequestParam("a") double altura) {
        return peso / (altura * altura);
    }

    @GetMapping("/antsuc/{num}") //EX008
    public String ret(@PathVariable int num) {
        return "Número: " + num
                + " | Antecessor: " + (num - 1)
                + " | Sucessor: " + (num + 1);
    }

    @GetMapping("/desconto") //EX009
    public double desc(@RequestParam("v") double value, @RequestParam("p") double percentual) {
        return value - (value * percentual / 100);
    }

    @GetMapping("/tabuada/{num}") //EX010
    public String tab(@PathVariable int num) {
        String res = "";
        for (int i = 0; i <= 10; i++) {
            res += num + " x " + i + " = " + (num * i) + "<br>";
        }
        return res;
    }

}
