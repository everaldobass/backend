package com.api.backend.controle;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.api.backend.modelo.ProdutoModelo;
import com.api.backend.modelo.RespostaModelo;
import com.api.backend.servico.ProdutoServico;


// Indica que esta classe é um controlador REST do Spring
@RestController
@CrossOrigin(origins = "*") // Permite requisições de qualquer origem

public class ProdutoControle {

    @Autowired
    private ProdutoServico ps;

    // Rota de teste
    @GetMapping("/")
    public String hello() {
        return "Hello, World!";
    }


    // Rota para listar produtos
    @GetMapping("/listar")
    public Iterable<ProdutoModelo> listarProdutos() {
        return ps.listarProdutos();
    }

    // Rota para cadastrar
    @PostMapping("/cadastrar")
    public ResponseEntity<?> cadastrarProduto(@RequestBody ProdutoModelo pm) {
        return ps.cadastrarProduto(pm);
    }

    // Rota para  atualizar 
    @PutMapping("/alterar")
    public ResponseEntity<?> alterarProduto(@RequestBody ProdutoModelo pm) {
        return ps.alterarProduto(pm);
    }

    // Rota para deletar 
    @DeleteMapping("/deletar/{codigo}")
    public ResponseEntity<RespostaModelo> deletarProduto(@PathVariable long codigo) {
        return ps.deletarProduto(codigo);
    }

}
