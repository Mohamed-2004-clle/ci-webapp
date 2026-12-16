package dz.univ.tp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class PageAccueilTest {

    private final PageAccueil page = new PageAccueil();

    @Test
    void shouldReturnTitleWithVersion() {
        assertEquals("Application Web CI - Version 4", page.titre(4));
    }

    @Test
    void shouldRejectVersionBelowOne() {
        assertThrows(IllegalArgumentException.class, () -> page.titre(0));
    }
}
