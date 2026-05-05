package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedido.mapper;

import com.fag.lucasmartins.arquitetura_software.core.domain.bo.*;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedido.dto.*;

import java.util.ArrayList;
import java.util.List;

public class PedidoEventMapper {

    public static PedidoBO toBO(PedidoEventDTO dto) {

        PedidoBO pedido = new PedidoBO();

        
        pedido.setCep(dto.getZipCode());

    
        PessoaBO pessoa = new PessoaBO();
        pessoa.setId(dto.getCustomerId());
        pedido.setPessoa(pessoa);

       
        List<PedidoProdutoBO> itens = new ArrayList<>();

        for (PedidoItemEventDTO itemDTO : dto.getOrderItems()) {

            PedidoProdutoBO item = new PedidoProdutoBO();

            item.setQuantidade(itemDTO.getAmount());

            
            ProdutoBO produto = new ProdutoBO();
            produto.setId(itemDTO.getSku());

            item.setProduto(produto);

            itens.add(item);
        }

        pedido.setItens(itens);

        return pedido;
    }
}