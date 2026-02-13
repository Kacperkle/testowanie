package cw1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ManagerListyTest {

    private ManagerListy manager;

    @BeforeEach
    void setUp() {
        manager = new ManagerListy();
    }

    @Test
    void testPustaListaNaPoczatku() {
        assertEquals(0, manager.pobierzRozmiar(),
                "Nowa lista powinna być pusta");
    }

    @Test
    void testDodajElementPoprawnie() {
        manager.dodajElement("A");
        manager.dodajElement("B");
        manager.dodajElement("C");

        assertEquals(3, manager.pobierzRozmiar(),
                "Po dodaniu 3 elementów rozmiar powinien wynosić 3");
    }
}

