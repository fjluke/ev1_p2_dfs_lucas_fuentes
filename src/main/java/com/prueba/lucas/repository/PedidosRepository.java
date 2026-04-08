package com.prueba.lucas.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.prueba.lucas.model.Pedidos;

@Repository
public class PedidosRepository {

    private List<Pedidos>listaPedidos = new ArrayList<>();

    private PedidosRepository(){
        listaPedidos.add(new Pedidos(null, null, null, null, null, 0, null, null));
        listaPedidos.add(new Pedidos(null, null, null, null, null, 0, null, null));
        listaPedidos.add(new Pedidos(null, null, null, null, null, 0, null, null));
        listaPedidos.add(new Pedidos(null, null, null, null, null, 0, null, null));
    }

    public List<Pedidos>obtenerPedidos(){
        return listaPedidos;
    }

    public Pedidos buscarPorId(int id){
        for(Pedidos p: listaPedidos){
            if(p.getId() == id){
                return p;
            }
        }
        return null;
    }

    public Pedidos buscarPorNombre(String nombre){
        for(Pedidos p: listaPedidos){
            if(p.getNombre().equalsIgnoreCase(nombre)){
                return p;
            }
        }
        return null;
    }

    public Pedidos buscarPorEmail(String email){
        for(Pedidos p: listaPedidos){
            if(p.getEmail().equalsIgnoreCase(email)){
                return p;
            }
        }
        return null;
    }

    public Pedidos buscarPorFono(String fono){
        for(Pedidos p: listaPedidos){
            if(p.getFono().equalsIgnoreCase(fono)){
                return p;
            }
        }
        return null;
    }

    public Pedidos buscarPorEstadoPedido(String estadoPedido){
        for(Pedidos p: listaPedidos){
            if(p.getEstadoPedido().equalsIgnoreCase(estadoPedido)){
                return p;
            }
        }
        return null;
    }

    public Pedidos buscarPorMontoTotal(int montoTotal){
        for(Pedidos p: listaPedidos){
            if(p.getMontoTotal() == montoTotal){
                return p;
            }
        }
        return null;
    }

    public Pedidos buscarPorTipoPedido(String tipoPedido){
        for(Pedidos p: listaPedidos){
            if(p.getTipoPedido().equalsIgnoreCase(tipoPedido)){
                return p;
            }
        }
        return null;
    }

    public Pedidos actualizar(Pedidos pedidos){
        for(int i = 0; i < listaPedidos.size(); i++){
            if(listaPedidos.get(i).getId()==pedidos.getId()){
                listaPedidos.set(i, pedidos);
                return pedidos;
            }
        }
        return null;
    }

    public void eliminar(int id){
        listaPedidos.removeIf(p -> p.getId() == id);
    }

    public Pedidos guardar(Pedidos pedidos){
        listaPedidos.add(pedidos);
        return pedidos;
    }

    public int totalPedidos(){
        return listaPedidos.size();
    }
}
