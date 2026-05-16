package ec.edu.uce.app;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;


public class Main {
    public static void main(String[] args) throws Exception {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Override
        public int run(String... args) {

            System.out.println("Conexion a base de datos");

            return 0;
        }
    }

}

