package com.prueba.lucas.service;

import com.prueba.lucas.exception.PedidosNotFoundException;
import com.prueba.lucas.model.Pedidos;
import com.prueba.lucas.repository.PedidosRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidosService {

    @Autowired
    private PedidosRepository pedidosRepository;

    public List<Pedidos> getPedidos() {
        return pedidosRepository.obtenerPedidos();
    }

    public Pedidos getPedidoPorId(int id) {
        Pedidos obj = pedidosRepository.buscarPorId(id);
        if (obj == null) throw new PedidosNotFoundException(id);
        return obj;
    }

    public Pedidos savePedido(Pedidos obj) {
        return pedidosRepository.guardar(obj);
    }

    public Pedidos updatePedido(int id, Pedidos obj) {
        if (pedidosRepository.buscarPorId(id) == null)
            throw new PedidosNotFoundException(id);

        return pedidosRepository.actualizar(obj);
    }

    public String deletePedido(int id) {
        if (pedidosRepository.buscarPorId(id) == null)
            throw new PedidosNotFoundException(id);

        pedidosRepository.eliminar(id);
        return "Pedido eliminado";
    }

    public int totalPedidos() {
        return pedidosRepository.totalPedidos();
    }
}