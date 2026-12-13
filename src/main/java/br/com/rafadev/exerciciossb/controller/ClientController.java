package br.com.rafadev.exerciciossb.controller;

import br.com.rafadev.exerciciossb.model.Client;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/client")
public class ClientController {

    @GetMapping("/any")
    public Client getClient() {
        return new Client(28, "Pedro", "123.456.789-00");
    }

}
