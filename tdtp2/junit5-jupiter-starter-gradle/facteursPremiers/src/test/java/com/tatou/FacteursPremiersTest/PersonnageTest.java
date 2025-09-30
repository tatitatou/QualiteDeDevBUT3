package com.tatou.FacteursPremiersTest;

import com.tatou.personnage.Personnage;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class PersonnageTest {
    @Test
    public void tourner_0_devrait_renvoyer_le_sens_de_base_NORD(){
        //given
        Personnage p = new Personnage();

        //when
        Personnage.Orientation sens = p.tourner(0);

        //then
        assertThat(sens).isEqualTo(Personnage.Orientation.NORD);
        assertThat(p.getOrientation()).isEqualTo(Personnage.Orientation.NORD);
    }
}
