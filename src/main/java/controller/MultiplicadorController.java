package controller;


import dto.MultiplicadorRequestDTO;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class MultiplicadorController {

    @Autowired
    private RabbitTemplate rabbitTemplate;


    public static final String FILA_SIMPLES = "multiplicador.simples.queue";

    @GetMapping("/multiplicar")
    public String multiplicar(
            @RequestParam("n1") int numero1,
            @RequestParam("n2") int numero2)
    {
        MultiplicadorRequestDTO requestDTO = new MultiplicadorRequestDTO(numero1, numero2);


        rabbitTemplate.convertAndSend(
                FILA_SIMPLES,
                requestDTO
        );

        return "Requisição de multiplicação (" + numero1 + " * " + numero2 + ") enviada para processamento assíncrono.";
    }
}