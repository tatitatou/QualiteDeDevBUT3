package com.tatou.personnage;

public class Personnage {

    public enum Orientation { NORD, EST, SUD, OUEST }

    private Orientation orientation = Orientation.NORD;

    /** Orientation courante du personnage */
    public Orientation getOrientation() {
        return orientation;
    }

    public Orientation tourner(int fois) {

        return orientation;
    }
}