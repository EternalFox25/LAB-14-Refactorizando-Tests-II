package com.lab12.models;
/*
- Verifique que la plataforma se asigna correctamente.
- Compruebe que showInformation() devuelve el formato correcto incluyendo la plataforma.
 */
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;

import static org.junit.jupiter.api.Assertions.*;


public class OnlineCourseTest {

    @Test
    @Tag("regression")
    @DisplayName("Confirma que el set y get de platform del objeto Course funciona")
    void testPlatformAssignedCorrectly() {
        OnlineCourse onlineC = new OnlineCourse("Prog Java", 30, "Teams");
        assertEquals("Teams", onlineC.getPlatform());
    }

    @ParameterizedTest
    @Tag("smoke")
    @CsvSource({
        /* title , duration, professor, platform */
            "Prog C++ , 60, Laura Boffa, Meet",
            "Prog Java , 100, Rafael Lopez, Meet",
            "Prog Python, 25, Daniel Silva, Teams",
            "Pintura , 50, Magdalena Perez, Meet",
            "Caligrafía ,60, John Doe, Teams"
    })//end CsvSource declaration
    @DisplayName("Verifica que el show information de online course este funcionando correctamente")
    void testShowInformation(String title, int duration, String professor, String platform) {
        OnlineCourse onlineC = new OnlineCourse(title, duration, professor, platform);
        assertEquals("[Online] " + title + "(" + duration + " hs) - Professor: " + professor + " - Platform: " + platform, onlineC.showInformation());
    }
    }