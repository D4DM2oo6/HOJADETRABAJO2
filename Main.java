import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {
        String ruta = "datos.txt";
        boolean debug = false;

        if (args != null) {
            for (String a : args) {
                if (a == null) continue;
                if (a.equalsIgnoreCase("--debug")) {
                    debug = true;
                } else if (!a.startsWith("--")) {
                    // primer argumento que no sea flag lo tomo como ruta
                    ruta = a.trim();
                }
            }
        }

        Pila<Integer> pila = new PilaArregloDinamico<>(10);
        CalculadoraPostfija calc = new CalculadoraPostfijaImpl(pila, debug);

        procesarArchivo(ruta, calc);
    }

    private static void procesarArchivo(String ruta, CalculadoraPostfija calc) {
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            int numLinea = 1;

            while ((linea = br.readLine()) != null) {
                String expr = linea.trim();
                if (expr.isEmpty()) {
                    numLinea++;
                    continue;
                }

                try {
                    int resultado = calc.evaluar(expr);
                    System.out.println(resultado);
                } catch (ExpresionInvalidaException | DivisionPorCeroException e) {
                    System.out.println("ERROR (línea " + numLinea + "): " + e.getMessage());
                }

                numLinea++;
            }

        } catch (IOException e) {
            System.out.println("No se pudo leer el archivo: " + ruta);
            System.out.println("Detalle: " + e.getMessage());
        }
    }
}
