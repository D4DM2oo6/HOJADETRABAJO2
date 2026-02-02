public class CalculadoraPostfijaImpl implements CalculadoraPostfija {

    private final Pila<Integer> pila;
    private final boolean debug;

    public CalculadoraPostfijaImpl(Pila<Integer> pila) {
        this(pila, false);
    }

    public CalculadoraPostfijaImpl(Pila<Integer> pila, boolean debug) {
        this.pila = pila;
        this.debug = debug;
    }

    @Override
    public int evaluar(String expresion) {
        if (expresion == null) {
            throw new ExpresionInvalidaException("La expresión es null.");
        }

        String limpia = expresion.trim();
        if (limpia.isEmpty()) {
            throw new ExpresionInvalidaException("La expresión está vacía.");
        }

        pila.limpiar();
        log("==================================================");
        log("Expresión: " + limpia);
        log("Pila inicial: " + pila);

        String[] tokens = limpia.split("\\s+");
        int paso = 1;

        for (String token : tokens) {
            log("\nPaso " + paso + " | Token: '" + token + "'");

            if (esEntero(token)) {
                int n = Integer.parseInt(token);
                pila.apilar(n);
                log("Acción: apilar(" + n + ")");
                log("Pila: " + pila);

            } else if (esOperador(token)) {
                if (pila.tamano() < 2) {
                    throw new ExpresionInvalidaException(
                            "Operandos insuficientes para el operador '" + token + "'."
                    );
                }

                int b = pila.desapilar();
                int a = pila.desapilar();
                log("Acción: desapilar() -> b=" + b + ", desapilar() -> a=" + a);

                int res = aplicarOperador(token, a, b);
                log("Operación: " + a + " " + token + " " + b + " = " + res);

                pila.apilar(res);
                log("Acción: apilar(" + res + ")");
                log("Pila: " + pila);

            } else {
                throw new ExpresionInvalidaException("Token inválido: '" + token + "'.");
            }

            paso++;
        }

        if (pila.tamano() != 1) {
            throw new ExpresionInvalidaException(
                    "La expresión no es válida: al final quedan " + pila.tamano() + " valores en la pila."
            );
        }

        int resultado = pila.desapilar();
        log("\nResultado final: " + resultado);
        log("==================================================");
        return resultado;
    }

    private void log(String msg) {
        if (debug) System.out.println(msg);
    }

    private boolean esOperador(String token) {
        return token.equals("+") || token.equals("-") || token.equals("*")
                || token.equals("/") || token.equals("%");
    }

    private int aplicarOperador(String op, int a, int b) {
        switch (op) {
            case "+":
                return a + b;
            case "-":
                return a - b;
            case "*":
                return a * b;
            case "/":
                if (b == 0) throw new DivisionPorCeroException("División entre cero.");
                return a / b;
            case "%":
                if (b == 0) throw new DivisionPorCeroException("Módulo entre cero.");
                return a % b;
            default:
                throw new ExpresionInvalidaException("Operador desconocido: " + op);
        }
    }

    private boolean esEntero(String token) {
        return token.matches("-?\\d+");
    }
}