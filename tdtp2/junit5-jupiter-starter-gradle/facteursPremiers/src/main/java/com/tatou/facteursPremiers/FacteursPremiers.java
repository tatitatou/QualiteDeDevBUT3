package com.tatou.facteursPremiers;

import java.util.ArrayList;
import java.util.List;

public class FacteursPremiers {

    public static List<Integer> generate(int n) {
        List<Integer> listFact = new ArrayList<>();
        int diviseur = 2;
        while (n > 1) {
            while (n % diviseur == 0) {
                listFact.add(diviseur);
                n /= diviseur; } diviseur++;
        }

        return listFact;
    }

}
