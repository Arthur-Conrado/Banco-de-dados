package com.javaspringatt.atividadebancodedados.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

public class AttAtividadeBanco {

    @GetMapping("/{id}")
    public ResponseEntity<AttBancoModel> buscarPorId(@PathVariable int id){
    }
    public ResponseEntity<> atualizarProduto(@PathVariable int id, @RequestBody produto)
    

}
