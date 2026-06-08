package org.example;

import static org.junit.jupiter.api.Assertions.*;

class JudetTest {

    @org.junit.jupiter.api.Test
    void compareTo() {
        Judet j1=new Judet("BC", "Bacau", "Est",275453, 8532);
        Judet j2=new Judet("BV", "Brasov", "Centru",275453, 8532);
        Judet j3=new Judet("BR", "Braila", "Centru",272953, 7532);
        assertEquals(0,j1.compareTo(j2));
        assertNotEquals(0,j2.compareTo(j3));
        //assertEquals(1,j1.compareTo(j3));
    }
}