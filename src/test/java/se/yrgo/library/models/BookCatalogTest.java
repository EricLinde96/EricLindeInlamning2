package se.yrgo.library.models;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Det här en testklass för BookCatalog, vi testar att lägga till en bok, hitta en bok, hitta en bok med ignorecase,
 * och ett med extra spacing.
 */
public class BookCatalogTest {

	private BookCatalog bc;
	private Book book1;

	public BookCatalogTest() {
		bc = new BookCatalog();
		book1 = new Book(1,"Learning Java","","","",0);
		bc.addBook(book1);
	}

	//G
	@Test
	public void testAddABook() {
        BookCatalog bc = new BookCatalog();  // Jag gör en ny katalog för just detta testet!
        Book book = new Book(1, "Kung Eric", "Ers Majestät", "000", "0", 999);
        bc.addBook(book);
        assertEquals(1, bc.getNumberOfBooks());
	}

	//G
	@Test
	public void testFindBook() {
        BookCatalog bc = new BookCatalog();  // Jag gör en ny katalog för just detta testet!
        Book book = new Book(1, "Kung Eric", "Ers Majestät", "000", "0", 999);
        bc.addBook(book);

        try {
            Book found = bc.findBook("Kung Eric");  // sök med exakt samma bokstäver
            assertEquals(book, found);
        } catch (BookNotFoundException e) {
            fail("Book should be found");
        }

	}

	//G
	@Test
	public void testFindBookIgnoringCase() {
        BookCatalog bc = new BookCatalog();
        Book book = new Book(1, "Kung Eric", "Ers Majestät", "000", "0", 999);
        bc.addBook(book);

        try {
            Book found = bc.findBook("kung eric");
            assertEquals(book, found);
        } catch (BookNotFoundException e) {
            fail("Book should be found since it is ignoring lower/higher case in the class");
        }

	}

	//G
	@Test
	public void testFindBookWithExtraSpaces() {
        BookCatalog bc = new BookCatalog();
        Book book = new Book(1, "Kung Eric", "Ers Majestät", "000", "0", 999);
        bc.addBook(book);

        try {
            Book found = bc.findBook("  Kung Eric  ");
            assertEquals(book, found);
        } catch (BookNotFoundException e) {
            fail("Book should be found ignoring extra spaces");
        }

	}

	//VG
	// This test should throw BookNotFoundException in order to pass.
	@Test
	public void testFindBookThatDoesntExist() throws BookNotFoundException {

	}

}
