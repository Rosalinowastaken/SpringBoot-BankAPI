package com.example.demo;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.demo.modelos.Cliente;
import com.example.demo.modelos.Cuenta;
import com.example.demo.modelos.CuentaEmpresarial;
import com.example.demo.modelos.CuentaPersonal;
import com.example.demo.modelos.Telefono;
import com.example.demo.servicios.IClienteServicio;
import com.example.demo.servicios.ICuentaServicio;

@Component
public class App implements CommandLineRunner {

    @Autowired
    private IClienteServicio clienteServicio;

    @Autowired
    private ICuentaServicio cuentaServicio;

    @Override
    public void run(String... args) throws Exception {
        crearCuentaBancaria();
        ingresarDinero();
        retirarDinero();
        realizarTransferencia();
        consultarSaldoCuenta();
        consultarSaldoEntidad();
        consultarClienteConMasDinero();
        consultarCompaniaConMasClientes();
        listarCuentasEmpresarialesNegativas();
        clienteMayorAval();
        listarClientes();
        contarClientesYCuentas();
        buscarCuentasPorCliente();
        buscarClientesPorCompania();
        eliminarCliente();
    }

    private void eliminarCliente() {
		// TODO Auto-generated method stub

	}

	private void listarClientes() {
        List<Cliente> clientes = clienteServicio.listarClientes();
        System.out.println("Listado de todos los clientes:");
        for (Cliente cliente : clientes) {
            System.out.println("Cliente: " + cliente.getNombre() + " | NIF: " + cliente.getNif() + " | Valor Aval: " + cliente.getValorAval());
        }
    }

    private void clienteMayorAval() {
        Optional<Cliente> clienteMayorAval = clienteServicio.buscarPorNif("12345678A");

        clienteMayorAval.ifPresentOrElse(
            cliente -> System.out.println("Cliente con mayor aval: " + cliente.getNombre()),
            () -> System.out.println("No se encontró ningún cliente.")
        );
    }

    private void consultarCompaniaConMasClientes() {
        Optional<String> compania = clienteServicio.consultarCompaniaConMasClientes();
        compania.ifPresentOrElse(
            nombre -> System.out.println("Compañía con más clientes: " + nombre),
            () -> System.out.println("No se encontró ninguna compañía.")
        );
    }

    private void listarCuentasEmpresarialesNegativas() {
        List<Cuenta> cuentasNegativas = cuentaServicio.listarCuentasEmpresarialesNegativas();
        if (cuentasNegativas.isEmpty()) {
            System.out.println("No hay cuentas empresariales con saldo negativo.");
        } else {
            System.out.println("Cuentas empresariales con saldo negativo:");
            for (Cuenta cuenta : cuentasNegativas) {
                System.out.println("- Nº Cuenta: " + cuenta.getNumeroCuenta() + " | Saldo: " + cuenta.getSaldo());
            }
        }
    }

    private void consultarClienteConMasDinero() {
        Optional<Cliente> cliente = clienteServicio.consultarClienteConMasDinero();
        cliente.ifPresentOrElse(
            c -> System.out.println("Cliente con más dinero: " + c.getNombre() + " (NIF: " + c.getNif() + ")"),
            () -> System.out.println("No se encontró ningún cliente.")
        );
    }


    private void consultarSaldoEntidad() {
        double saldoTotal = cuentaServicio.consultarSaldoTotal();
        System.out.println("Saldo total de la entidad financiera: " + saldoTotal);
    }

    private void consultarSaldoCuenta() {
        String numeroCuenta = "12345"; 
        Optional<Cuenta> cuentaOptional = cuentaServicio.buscarPorNumeroCuenta(numeroCuenta);

        if (cuentaOptional.isPresent()) {
            Cuenta cuenta = cuentaOptional.get();
            System.out.println("Detalles de la cuenta:");
            System.out.println("Número de cuenta: " + cuenta.getNumeroCuenta());
            System.out.println("Saldo: " + cuenta.getSaldo());

            cuenta.getTitulares().forEach(cliente -> {
                System.out.println(" - " + cliente.getNombre() + " (NIF: " + cliente.getNif() + ")");
            });

            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
            System.out.println("Fecha y hora actual: " + sdf.format(new Date()));
        } else {
            System.out.println("No se encontró una cuenta con ese número.");
        }
    }

    private void realizarTransferencia() {
        String cuentaOrigen = "12345";
        String cuentaDestino = "67890"; 
        double cantidad = 200; 

        Cuenta cuentaOrigenObj = cuentaServicio.buscarPorNumeroCuenta(cuentaOrigen)
                                               .orElseThrow(() -> new RuntimeException("Cuenta origen no encontrada"));
        Cuenta cuentaDestinoObj = cuentaServicio.buscarPorNumeroCuenta(cuentaDestino)
                                                .orElseThrow(() -> new RuntimeException("Cuenta destino no encontrada"));

        try {
            cuentaOrigenObj.transferir(cuentaDestinoObj, cantidad); 
            System.out.println("Saldo actualizado de la cuenta origen: " + cuentaOrigenObj.getSaldo());
            System.out.println("Saldo actualizado de la cuenta destino: " + cuentaDestinoObj.getSaldo());

            cuentaServicio.insertar(cuentaOrigenObj);
            cuentaServicio.insertar(cuentaDestinoObj);
        } catch (Exception e) {
            System.out.println("Error al realizar la transferencia: " + e.getMessage());
        }
    }

    private void retirarDinero() {
        String numeroCuenta = "12345";
        double cantidad = 300;

        Cuenta cuenta = cuentaServicio.buscarPorNumeroCuenta(numeroCuenta)
                                      .orElseThrow(() -> new RuntimeException("Cuenta no encontrada"));
        try {
            cuenta.retirar(cantidad);
            System.out.println("Saldo actualizado de la cuenta " + numeroCuenta + ": " + cuenta.getSaldo());
            cuentaServicio.insertar(cuenta);
        } catch (Exception e) {
            System.out.println("Error al retirar dinero: " + e.getMessage());
        }
    }

    private void ingresarDinero() {
        String numeroCuenta = "12345";
        double cantidad = 500;

        Cuenta cuenta = cuentaServicio.buscarPorNumeroCuenta(numeroCuenta)
                                      .orElseThrow(() -> new RuntimeException("Cuenta no encontrada"));

        cuenta.ingresar(cantidad);
        System.out.println("Saldo actualizado de la cuenta " + numeroCuenta + ": " + cuenta.getSaldo());
        cuentaServicio.insertar(cuenta);
    }

    private void crearCuentaBancaria() {
        Telefono telefono1 = new Telefono("609123456", "Movistar");
        Telefono telefono2 = new Telefono("612654321", "Vodafone");

        Cliente cliente1 = Cliente.builder()
                                  .nif("12345678A")
                                  .nombre("Juan Pérez")
                                  .valorAval(5000)
                                  .telefono(telefono1)
                                  .build();

        Cliente cliente2 = Cliente.builder()
                                  .nif("23456789B")
                                  .nombre("Ana López")
                                  .valorAval(8000)
                                  .telefono(telefono2)
                                  .build();

        clienteServicio.insertar(cliente1);
        clienteServicio.insertar(cliente2);

        CuentaPersonal cuentaPersonal = CuentaPersonal.builder()
                                                      .numeroCuenta("12345")
                                                      .saldo(1000)
                                                      .titulares(List.of(cliente1))
                                                      .tieneTarjetaCredito(true)
                                                      .build();

        CuentaEmpresarial cuentaEmpresarial = CuentaEmpresarial.builder()
                                                              .numeroCuenta("67890")
                                                              .saldo(1500)
                                                              .titulares(List.of(cliente2))
                                                              .nombreEmpresa("Empresarial")
                                                              .build();

        cuentaServicio.insertar(cuentaPersonal);
        cuentaServicio.insertar(cuentaEmpresarial);
    }

    private void contarClientesYCuentas() {
        long totalClientes = clienteServicio.contarClientes();
        long totalCuentas = cuentaServicio.contarCuentas();

        System.out.println("Número total de clientes: " + totalClientes);
        System.out.println("Número total de cuentas: " + totalCuentas);
    }

    private void buscarCuentasPorCliente() {
        String nif = "12345678A";
        List<Cuenta> cuentas = cuentaServicio.buscarCuentasPorCliente(nif);

        System.out.println("Cuentas del cliente con NIF " + nif + ":");
        for (Cuenta cuenta : cuentas) {
            System.out.println("- Cuenta: " + cuenta.getNumeroCuenta() + " | Saldo: " + cuenta.getSaldo());
        }
    }

    private void buscarClientesPorCompania() {
        String compania = "Movistar";
        List<Cliente> clientes = cuentaServicio.buscarClientesPorCompania(compania);

        System.out.println("Clientes asociados a la compañía " + compania + ":");
        for (Cliente cliente : clientes) {
            System.out.println("- " + cliente.getNombre() + " | NIF: " + cliente.getNif());
        }
    }

}
