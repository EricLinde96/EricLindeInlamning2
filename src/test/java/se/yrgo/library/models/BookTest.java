package se.yrgo.library.models;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Det här är en testklass för Book där vi tittar utifall en bok är samma eller inte
 */
class BookTest {

    //G
    @Test
    public void test2EqualBooks() {
        Book b1 = new Book(1, "King Kong", "Godzilla", "123", "Fiction", 100);
        Book b2 = new Book(1, "King Kong", "Godzilla", "123", "Fiction", 200);
        assertEquals(b1, b2);
    }


    //G
    @Test
    public void test2NonEqualBooks() {
        Book b1 = new Book(1, "King Kong", "Godzilla", "123", "Fiction", 100);
        Book b2 = new Book(2, "Zlatan", "Zlatko", "111", "Sport", 200);
        assertNotEquals(b1, b2);
    }
}
