package com.api.backend.servico;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.api.backend.modelo.ProdutoModelo;
import com.api.backend.modelo.RespostaModelo;
import com.api.backend.repositorio.ProdutoRepositorio;


// Indica que esta classe é um serviço do Spring
@Service
public class ProdutoServico {

    @Autowired
    private ProdutoRepositorio pr;

    @Autowired
    private RespostaModelo rm;

    // Métodos de serviço para gerenciar produtos podem ser adicionados aqui
    public Iterable<ProdutoModelo> listarProdutos() {
        return pr.findAll();

    }



    // Métodos para cadastrar produtos
    public ResponseEntity<?> cadastrarProduto(ProdutoModelo pm) {
        if(pm.getNome().equals("")) {
            rm.setMensagem("O nome do produto é obrigatório.");
            return  new ResponseEntity<RespostaModelo>(rm, HttpStatus.BAD_REQUEST);

        } else if(pm.getMarca().equals("")) {
            rm.setMensagem("A marca do produto é obrigatória.");
            return  new ResponseEntity<RespostaModelo>(rm, HttpStatus.BAD_REQUEST);

        } else {
            pr.save(pm);
            rm.setMensagem("Produto cadastrado com sucesso.");
            return new ResponseEntity<RespostaModelo>(rm, HttpStatus.CREATED);
        }
        
    }



    // Métodos para atualizar produtos
        public ResponseEntity<?> alterarProduto(ProdutoModelo pm) {
        if(pm.getNome().equals("")) {
            rm.setMensagem("O nome do produto é obrigatório.");
            return  new ResponseEntity<RespostaModelo>(rm, HttpStatus.BAD_REQUEST);

        } else if(pm.getMarca().equals("")) {
            rm.setMensagem("A marca do produto é obrigatória.");
            return  new ResponseEntity<RespostaModelo>(rm, HttpStatus.BAD_REQUEST);

        } else {
            pr.save(pm);
            rm.setMensagem("Produto alterado com sucesso.");
            return new ResponseEntity<RespostaModelo>(rm, HttpStatus.OK);
        }
        
    }
    
    
    // Métodos para deletar produtos
    public ResponseEntity<RespostaModelo> deletarProduto(long codigo) {
        pr.deleteById(codigo);
        rm.setMensagem("Produto deletado com sucesso.");
        return new ResponseEntity<RespostaModelo>(rm, HttpStatus.OK);
    }


}
