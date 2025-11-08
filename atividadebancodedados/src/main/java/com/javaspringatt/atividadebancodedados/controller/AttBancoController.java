package com.javaspringatt.atividadebancodedados.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping ("/api/")
public class AttAtividadeBanco {

    @GetMapping
    public ResponseEntity<AttAtividadeBanco> listar(@RequestParam String param) {
        return new String();
    }
    
    public ResponseEntity<AttBancoModel> buscarPorId(@PathVariable int id){

    }
    public ResponseEntity<> atualizarProduto(@PathVariable int id, @RequestBody produto)


}
