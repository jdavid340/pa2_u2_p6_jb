package ec.edu.uce.app;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.ClienteService;
import ec.edu.uce.application.service.EmpleadoService;
import ec.edu.uce.domain.model.Cliente;
import ec.edu.uce.domain.model.Pedido;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import jakarta.inject.Inject;

public class Main {
    public static void main(String[] args) throws Exception {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private ClienteService cs;

        @Inject
        private EmpleadoService es;

        @Override
        public int run(String... args) {

            Cliente cliente = new Cliente();
            cliente.setCedula("1712345678");
            cliente.setNombre("Juan Pérez");

            Pedido pedido1 = new Pedido();
            pedido1.setTotal(100.0);
            pedido1.setFecha(LocalDate.now());

            Pedido pedido2 = new Pedido();
            pedido2.setTotal(200.0);
            pedido2.setFecha(LocalDate.now());

            pedido1.setCliente(cliente);
            pedido2.setCliente(cliente);

            List<Pedido> pedidos=new ArrayList<>();
            pedidos.add(pedido1);
            pedidos.add(pedido2);

            cliente.setPedidos(pedidos);

            cs.crearCliente(cliente);
            return 0;
        }

    }
}
