package es.albertqc.primeratarea;

import java.util.ArrayList;

public class BuscaPrimo {

    // lista para almacenar los números primos que ya han sido calculados
    private ArrayList<Long> primosCalculados;

    // constructor
    public BuscaPrimo() {
        primosCalculados = new ArrayList<>();
    }

    // método para validar el número ingresado dentro del rango permitido
    public boolean esNumeroValido(String input) {
        try {
            int numero = Integer.parseInt(input);
            return numero >= 1 && numero <= 999999; // rango permitido
        } catch (NumberFormatException e) {
            return false; // no es un número válido
        }
    }

    // método que obtiene el enésimo número primo que inserte el usuario
    public long obtenerPrimo(int n) {
        // si el número primo ya está calculado lo devolvemos
        if (n <= primosCalculados.size()) {
            return primosCalculados.get(n - 1); // -1 porque empezamos desde el 0
        }

        // si no ha sido calculado, comenzamos desde el último primo conocido
        int count = primosCalculados.size();
        long num = primosCalculados.isEmpty() ? 1 : primosCalculados.get(count - 1);

        // seguiremos calculando primos hasta encontrar el enésimo
        while (count < n) {
            num++;
            boolean esPrimo = true;

            // verificaremos si el número es primo
            for (long i = 2; i <= Math.sqrt(num); i++) {
                if (num % i == 0) {
                    esPrimo = false;
                    break;
                }
            }

            // si es primo, lo añadimos a la lista
            if (esPrimo) {
                primosCalculados.add(num);
                count++;
            }
        }

        // finalmente devolveremos el enésimo número primo
        return num;
    }
}


