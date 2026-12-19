package bj.devops;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CalculatriceTest {

    private final Calculatrice calculatrice = new Calculatrice();

    @Test
    void additionnerDeuxNombres() {
        assertEquals(5, calculatrice.additionner(2, 3));
    }

    @Test
    void multiplierDeuxNombres() {
        assertEquals(12, calculatrice.multiplier(3, 4));
    }
}