package com.prueba.lucas.controller;

import com.prueba.lucas.model.Pedidos;
import com.prueba.lucas.service.PedidosService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/v1/pedidos")
public class PedidosController {

    @Autowired
    private PedidosService pedidosService;

    @GetMapping
    public ResponseEntity<List<Pedidos>> listar() {
        return ResponseEntity.ok(pedidosService.getPedidos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedidos> buscar(@PathVariable int id) {
        return ResponseEntity.ok(pedidosService.getPedidoPorId(id));
    }

    @PostMapping
    public ResponseEntity<Pedidos> crear(@Valid @RequestBody Pedidos pedido) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(pedidosService.savePedido(pedido));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pedidos> actualizar(@PathVariable int id, @Valid @RequestBody Pedidos pedido) {
        return ResponseEntity.ok(pedidosService.updatePedido(id, pedido));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        pedidosService.deletePedido(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/total")
    public ResponseEntity<Integer> total() {
        return ResponseEntity.ok(pedidosService.totalPedidos());
    }
}