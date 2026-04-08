package com.prueba.lucas.model;

import java.time.LocalDate;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Pedidos {
    private Long id;

    @NotBlank(message = "El nombre no puede estar vacio")
    private String nombre;

    @NotBlank(message = "El email no puede estar vacio")
    private String email;

    @NotBlank(message = "El telefono no puede estar vacio")
    private String fono;

    @NotBlank(message = "El estado del pedido no puede quedar en blanco")
    private String estadoPedido;

    @Min(value = 0, message = "El monto total no puede ser negativo")
    private double montoTotal;

    @NotBlank(message = "El tipo de pedido no puede quedar en blanco")
    private String tipoPedido;

    @NotBlank(message = "La fecha del pedido no puede estar vacia")
    private LocalDate fechaPedido;

}
