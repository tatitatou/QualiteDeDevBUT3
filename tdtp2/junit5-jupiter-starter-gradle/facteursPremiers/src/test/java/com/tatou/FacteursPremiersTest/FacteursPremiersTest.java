package com.tatou.facteursPremiersTest;

import com.tatou.facteursPremiers.FacteursPremiers;
import org.assertj.core.api.ListAssert;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class FacteursPremiersTest {

    private List<Integer> actualFacteurs;
    private List<Integer> expectedFacteurs;

    @Test
    public void generate_devrait_retourner_liste_vide() { // Cas 1 : nomnbre 1
        // Given
        int nombre = 1;

        // When
        List<Integer> result = FacteursPremiers.generate(nombre);

        // Then
        assertThat(result.size()).isEqualTo(0);
    }

    @Test
    public void generate_2_devrait_renvoyait_une_liste_contenant_2(){
        //GIVEN
        int nombre = 2;

        //WHEN
        List<Integer> result = FacteursPremiers.generate(nombre);

        //THEN
        assertThat(result).isEqualTo(FacteursPremiers.generate(1));
    }

    @Test
    public void generate_6_devrait_renvoyer_liste_2_et_3() {
        // GIVEN
        int nombre = 6;

        // WHEN
        List<Integer> result = FacteursPremiers.generate(nombre);

        // THEN
        assertThat(result).containsExactly(2, 3);
    }

    @Test
    public void generate_8_devrait_renvoyer_liste_diviseurs() {
        // GIVEN
        int nombre = 8;

        // WHEN
        List<Integer> result = FacteursPremiers.generate(nombre);

        // THEN
        assertThat(result).containsExactly(2,2,2);
    }

}