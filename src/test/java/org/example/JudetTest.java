package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JudetTest {

    @Test
    void compareTo() {
        Judet j1=new Judet("BC", "Bacau", "Est",275453, 8532);
        Judet j2=new Judet("BV", "Brasov", "Centru",275453, 8532);
        Judet j3=new Judet("BR", "Braila", "Centru",272953, 7532);
        Judet j4=new Judet("BR", "Braila", "Centru",272953, 0);
        assertEquals(0,j1.compareTo(j2));
        assertNotEquals(0,j2.compareTo(j3));
        assertThrows(IllegalArgumentException.class, ()->j1.compareTo(j4));
        //assertEquals(1,j1.compareTo(j3));
    }
    @Test
    void Test2(){
        Judet j1=new Judet("BC", "Bacau", "Est",275453, 8532);
        assertTrue(j1.getCod().toLowerCase().contains("bc"));
    }
    @Test
    void setNrLocuitori(){
        Judet j1=new Judet("BC", "Bacau", "Est",275453, 8532);
        assertThrows(IllegalArgumentException.class, () -> j1.setNrLocuitori(-1));
    }
    @Test
    void setSuprafata(){
        Judet j1=new Judet("BC", "Bacau", "Est",275453, 8532);
        assertThrows(IllegalArgumentException.class, () -> j1.setSuprafata(-20000));
    }

}