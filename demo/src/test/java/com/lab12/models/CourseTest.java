package com.lab12.models;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;


@TestMethodOrder(OrderAnnotation.class)
public class CourseTest {

    private Course course;

    @BeforeAll
    static void beforeAll(){
        System.out.println("Comenzando tests de Course");
    } 

    @BeforeEach
     void setUp() {
        course = null; 
        System.out.println("Limpiando datos antes del test.");
    }

    @AfterEach
    void cleanUp() {
        course = null;
        System.out.println("Objetos limpiados después del test.");
    }



    @Test
    @Order(2)
    @Tag("regression")
    @DisplayName("Test para verificar la correcta creación del objeto Course con un profesor asignado.")
    void testConstructorWithProfessor() {
        course = new Course("Testing", 60, "Laura Boffa");
        assertTrue(course.getTitle().equals("Testing") && 60 == course.getDuration() &&  course.getProfessor().equals("Laura Boffa"));
    }

    @Test
    @Order(1)
    @Tag("ignore")
    @DisplayName("Test para verificar la correcta creación del objeto Course sin un profesor asignado.")
    void testConstructorWithoutProfessor() {
        course = new Course("Prog Java", 60);
        assertTrue(course.getTitle().equals("Prog Java") && 60 == course.getDuration() &&  course.getProfessor().equals("Unassigned"));
    }

    @Test
    @Order(3)
    @Tag("smoke")
    @DisplayName("Test para verificar que la information se muestra de forma correcta con el método showInformation.")
    void testShowInformation() {
        course = new Course("Prog Java", 60, "Laura Boffa");
        String expected = "Prog Java(60 hs) - Professor: Laura Boffa";
        assertEquals(expected, course.showInformation());
    }
    @AfterAll
    static void afterAll(){
        System.out.println("Finalizado los tests de Course");
    }
}
