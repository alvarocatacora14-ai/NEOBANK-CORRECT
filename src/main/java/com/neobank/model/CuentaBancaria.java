package com.neobank.model;

import com.neobank.model.enums.EstadoCuenta;
import com.neobank.model.enums.TipoCuenta;
import io.micronaut.data.annotation.*;
import io.micronaut.data.model.naming.NamingStrategies;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@MappedEntity(
        value = "cuenta_bancaria",
        namingStrategy = NamingStrategies.UnderScoreSeparatedLowerCase.class
)
@Data
@NoArgsConstructor
public class CuentaBancaria {

    @Id
    @GeneratedValue(GeneratedValue.Type.AUTO)
    private Long id;

    private String numeroCuenta;
    private Long idCliente;
    private TipoCuenta tipoCuenta;
    private BigDecimal saldo;
    private EstadoCuenta estado = EstadoCuenta.ACTIVA;
}