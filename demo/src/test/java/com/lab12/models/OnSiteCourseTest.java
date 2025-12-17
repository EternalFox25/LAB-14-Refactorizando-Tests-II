package com.lab12.models;
/*
- Pruebe que se asignen correctamente el aula y el cupo máximo.
- Verifique que showInformation() contenga toda la información correctamente formateada.
*/
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EmptySource;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;

@TestMethodOrder(OrderAnnotation.class)
public class OnSiteCourseTest {
    OnSiteCourse onSiteC;

        @BeforeEach
     void setUp() {
        onSiteC = null; 
        System.out.println("Limpiando datos antes del test.");
    }

    @AfterEach
    void cleanUp() {
        onSiteC = null;
        System.out.println("Objetos limpiados después del test.");
    }

    
    @Test
    @Order(1)
    @Tag("regression")
    @DisplayName("Test del correcto funcionamiento de get y set de duration y maxQuota")
    void testRoomAndMaxCapacityAssigned() {
        onSiteC = new OnSiteCourse("Dibujo Tec", 50, 8, 50);
        onSiteC.setRoom(6);
        onSiteC.setMaxQuota(20);
        assertTrue(6 == onSiteC.getRoom() && 20 == onSiteC.getMaxQuota());
    }

    @Test
    @Order(3)
    @Tag("regression")
    @DisplayName("Test de correcto display de información con showInformation cuando se le pasa professor")
    void testShowInformationFormatted() {
        onSiteC = new OnSiteCourse("Dibujo Tec", 50, "Laura Boffa", 6, 20);
        assertEquals("[On Site] Dibujo Tec(50 hs) - Professor: Laura Boffa Room: 6 Quota: 20", onSiteC.showInformation());
    }

    @ParameterizedTest
    @Order(2)
    @Tag("smoke")
    @EmptySource
    @DisplayName("Test de correcto display de información con showInformation cuando se le pasa como null el professor")
    void testEmptyOnSiteCourse(String prof){
        onSiteC = new OnSiteCourse("Dibujo Tec", 50, prof, 6, 20);
        assertEquals("[On Site] Dibujo Tec(50 hs) - Professor:  Room: 6 Quota: 20" , onSiteC.showInformation());
    }
}