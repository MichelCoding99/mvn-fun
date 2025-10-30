package de.factorizer;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

/**
 * Non-public implementation of the Factorizer singleton component.
 */
class FactorizerImpl implements Factorizer {

    // 1. Singleton-Implementierung (lazy)
    private static Factorizer instance = null;

    private FactorizerImpl() {
        // Privater Konstruktor verhindert Instanziierung von außen
    }

    /**
     * Static factory method for the singleton instance.
     * @return Singleton instance
     */
    static Factorizer getInstance() {
        if (instance == null) {
            instance = new FactorizerImpl();
        }
        return instance;
    }

    // 2. Interface-Methoden
    @Override
    public void run(String[] args) {
        Stream.of(args)
            .map(Integer::valueOf)
            .forEach(n -> {
                List<Integer> factors = factorize(n);
                // (n > 1) ist eine bessere Primzahl-Prüfung als die im README
                boolean isPrime = factors.size() == 1 && n > 1; 
                System.out.println(
                    String.format(" - n=%d -> %s%s", n, factors, isPrime ? " (prime number)" : "")
                );
            });
    }

    @Override
    public List<Integer> factorize(Integer n) {
        // --- KORREKTUR FÜR NEGATIVE ZAHLEN ---
        if (n < 0) {
            throw new IllegalArgumentException("illegal negative parameter: " + n);
        }

        List<Integer> factors = new ArrayList<>();

        // --- KORREKTUR FÜR 0 UND 1 ---
        // Behandelt die "Corner Cases" 0 und 1 sofort, um Schleifen zu vermeiden.
        if (n == 0) {
            return factors; // Leere Liste, wie im Test verlangt
        }
        if (n == 1) {
            factors.add(1);
            return factors; // [1], wie im Test verlangt
        }

        int num = n;

        // 2er-Faktoren herausziehen
        while (num % 2 == 0) {
            factors.add(2);
            num /= 2;
        }

        // --- KORREKTUR FÜR INTEGER OVERFLOW ---
        // (long)i * i <= num verhindert einen Overflow-Bug bei großen Zahlen.
        // Die Schleife prüft ungerade Faktoren ab 3.
        for (int i = 3; (long)i * i <= num; i += 2) {
            while (num % i == 0) {
                factors.add(i);
                num /= i;
            }
        }

        // Wenn num > 1 übrig bleibt (nicht > 2), ist es selbst eine Primzahl
        if (num > 1) {
            factors.add(num);
        }

        return factors;
    }
}
