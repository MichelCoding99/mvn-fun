package com.mycompany.app;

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
        // Dies ist die Stream-Implementierung aus dem README-Bild
        Stream.of(args)
            .map(Integer::valueOf)
            .forEach(n -> {
                List<Integer> factors = factorize(n);
                boolean isPrime = factors.size() == 1 && factors.get(0).equals(n);
                System.out.println(
                    String.format(" - n=%d -> %s%s", n, factors, isPrime ? " (prime number)" : "")
                );
            });
    }

    @Override
    public List<Integer> factorize(Integer n) {
        // Dies ist der Algorithmus zur Primfaktorzerlegung
        List<Integer> factors = new ArrayList<>();
        int num = n;

        // 2er-Faktoren herausziehen
        while (num % 2 == 0) {
            factors.add(2);
            num /= 2;
        }

        // Ungerade Faktoren ab 3 prüfen
        for (int i = 3; i * i <= num; i += 2) {
            while (num % i == 0) {
                factors.add(i);
                num /= i;
            }
        }

        // Wenn num > 2 übrig bleibt, ist es selbst eine Primzahl
        if (num > 2) {
            factors.add(num);
        }

        // Sonderfall für n=1 (das README testet dies in Challenge 10)
        if (n == 1) {
            factors.add(1);
        }

        return factors;
    }
}