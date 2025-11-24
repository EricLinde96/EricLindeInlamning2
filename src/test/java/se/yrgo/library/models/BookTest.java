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

        assertEquals(b1.getTitle(), b2.getTitle());
        assertEquals(b1.getAuthor(), b2.getAuthor());
        assertEquals(b1.getIsbn(), b2.getIsbn());

	}

	//G
	@Test
	public void test2NonEqualBooks() {
        Book b1 = new Book(1, "King Kong", "Godzilla", "123", "Fiction", 100);
        Book b2 = new Book(1, "Zlatan", "Zlatko", "111", "Sport", 200);
        assertNotEquals(b1.getTitle(), b2.getTitle());
        assertNotEquals(b1.getAuthor(), b2.getAuthor());
        assertNotEquals(b1.getIsbn(), b2.getIsbn());
	}

}
