import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import com.squin.SingleLinkedListNoTail;

public class SingleLinkedListNoTailTest {
    ByteArrayOutputStream contentStream = new ByteArrayOutputStream();
    PrintStream originalOut = System.out;

    @Test
    void testInsertFirst() {
        SingleLinkedListNoTail<Integer> list = new SingleLinkedListNoTail<Integer>();
        list.insertFirst(15);
        assertEquals(list.head.data, 15);
        list.insertFirst(2);
        assertEquals(list.head.data, 2);
        assertEquals(list.head.next.data, 15);

    }

    @Test
    void testInsertLast() {
        SingleLinkedListNoTail<Integer> list = new SingleLinkedListNoTail<Integer>();
        list.insertLast(15);
        assertEquals(list.getLast().data, 15);
        list.insertLast(2);
        assertEquals(list.getLast().data, 2);
    }

    @Test
    void testInsertAfter() {
        SingleLinkedListNoTail<Integer> list = new SingleLinkedListNoTail<Integer>();
        System.setOut(new PrintStream(contentStream));
        list.insertAfter(16, 5);
        String output = contentStream.toString();

        assertEquals("List Is Empty \n", output);

        list.insertFirst(15); // check testAddFirst if either one of
        list.insertFirst(2); // these insertions fail
        list.insertAfter(15, 16);
        contentStream.reset();
        list.insertAfter(41, 6);
        output = contentStream.toString();

        assertEquals("Destination Not Found \n", output);

        assertEquals(list.getLast().data, 16);

        list.insertAfter(2, 7);

        assertEquals(list.head.next.data, 7);

        System.setOut(originalOut);
    }

    @Test
    void testInsertInBetween() {
        SingleLinkedListNoTail<Integer> list = new SingleLinkedListNoTail<Integer>();
        System.setOut(new PrintStream(contentStream));
        list.insertInBetween(1, 2, 4);
        String output = contentStream.toString();
        assertEquals("List Is Empty \n", output);
        contentStream.reset();
        list.insertFirst(2);
        list.insertFirst(1);
        list.insertInBetween(1, 2, 4);
        assertEquals(list.head.next.data, 4);
        list.insertInBetween(4, 6, 3);
        output = contentStream.toString();
        assertEquals("Destination Not Found \n", output);
        System.setOut(originalOut);
    }

    @Test
    void testDeleteFirst() {
        SingleLinkedListNoTail<Integer> list = new SingleLinkedListNoTail<Integer>();
        System.setOut(new PrintStream(contentStream));
        list.deleteFirst();
        String output = contentStream.toString();
        assertEquals("List Is Empty \n", output);
        contentStream.reset();
        list.insertFirst(15);
        list.deleteFirst();
        assertEquals(null, list.head);
        list.insertFirst(1);
        list.insertFirst(3);
        list.deleteFirst();
        assertEquals(1, list.head.data);
    }

    @Test
    void testDeleteLast() {
        SingleLinkedListNoTail<Integer> list = new SingleLinkedListNoTail<Integer>();
        System.setOut(new PrintStream(contentStream));
        list.deleteLast();
        String output = contentStream.toString();
        assertEquals("List Is Empty \n", output);
        contentStream.reset();
        list.insertLast(15);
        list.deleteLast();
        assertEquals(null, list.head);
        list.insertLast(1);
        list.insertLast(3);
        list.deleteLast();
        assertEquals(1, list.getLast().data);
    }

    @Test
    void testDeleteAfterNode() {
        SingleLinkedListNoTail<Integer> list = new SingleLinkedListNoTail<Integer>();
        System.setOut(new PrintStream(contentStream));
        list.deleteAfterNode(1);
        String output = contentStream.toString();
        contentStream.reset();
        assertEquals("List Is Empty \n", output);
        contentStream.toString();
        list.insertFirst(2);
        list.insertFirst(1);
        list.deleteAfterNode(13);
        output = contentStream.toString();
        contentStream.reset();
        assertEquals("Destination Not Found \n", output);
        list.deleteAfterNode(1);
        assertEquals(null, list.head.next);
        list.insertFirst(2);
        list.insertFirst(3);
        list.deleteAfterNode(3);
        assertEquals(1, list.head.next.data);
        System.setOut(originalOut);
    }

    @Test
    void testDeleteNode() {
        SingleLinkedListNoTail<Integer> list = new SingleLinkedListNoTail<Integer>();
        System.setOut(new PrintStream(contentStream));
        list.deleteNode(1);
        String output = contentStream.toString();
        contentStream.reset();
        assertEquals("List Is Empty \n", output); // test empty list
        list.insertFirst(2);
        list.insertFirst(1);
        list.deleteNode(13);
        output = contentStream.toString();
        contentStream.reset();
        assertEquals("Destination Not Found \n", output); // test destination not found
        list.deleteNode(2);
        assertEquals(null, list.head.next); // test delete last
        list.insertFirst(2);
        list.insertFirst(3);
        list.deleteAfterNode(3);
        assertEquals(1, list.head.next.data); // test delete inbetween
        System.setOut(originalOut);
    }

    @Test
    void testDisplayList() {
        SingleLinkedListNoTail<Integer> list = new SingleLinkedListNoTail<Integer>();
        System.setOut(new PrintStream(contentStream));
        list.displayList();
        String output = contentStream.toString();
        assertEquals("List Is Empty \n", output);
        contentStream.reset();
        list.insertFirst(3);
        list.insertFirst(2);
        list.insertFirst(1);
        list.displayList();
        output = contentStream.toString();
        assertEquals("Node Number: 1, With Value: 1\n" +
                "Node Number: 2, With Value: 2\n" +
                "Node Number: 3, With Value: 3\n", output);
        System.setOut(originalOut);
    }

    @Test
    void testDispalyPreSuccNode() {
        SingleLinkedListNoTail<Integer> list = new SingleLinkedListNoTail<Integer>();
        System.setOut(new PrintStream(contentStream));
        list.displayPreSussNode(1);
        String output = contentStream.toString();
        contentStream.reset();
        assertEquals("List Is Empty \n", output);
        list.insertFirst(3);
        list.displayPreSussNode(3);
        output = contentStream.toString();
        assertEquals("Unable To Locate Predecessor/Seccessor \n", output);
        contentStream.reset();
        list.insertFirst(2);
        list.insertFirst(1);
        list.displayPreSussNode(2);
        output = contentStream.toString();
        assertEquals("Predecessor: 1, Successor: 3\n", output);
        System.setOut(originalOut);
    }

    @Test
    void testDisplayFirst() {
        SingleLinkedListNoTail<Integer> list = new SingleLinkedListNoTail<Integer>();
        System.setOut(new PrintStream(contentStream));
        list.displayFirst();
        String output = contentStream.toString();
        assertEquals("List Is Empty \n", output);
        contentStream.reset();
        list.insertFirst(1);
        list.displayFirst();
        output = contentStream.toString();
        assertEquals("1\n", output);
        contentStream.reset();
        System.setOut(originalOut);

    }

    @Test
    void testDisplayLast() {
        SingleLinkedListNoTail<Integer> list = new SingleLinkedListNoTail<Integer>();
        System.setOut(new PrintStream(contentStream));
        list.displayLast();
        String output = contentStream.toString();
        assertEquals("List Is Empty \n", output);
        contentStream.reset();
        list.insertFirst(1);
        list.displayLast();
        output = contentStream.toString();
        assertEquals("1\n", output);
        contentStream.reset();
        System.setOut(originalOut);
    }

    @Test
    void testDisplayCount() {
        SingleLinkedListNoTail<Integer> list = new SingleLinkedListNoTail<Integer>();
        System.setOut(new PrintStream(contentStream));
        list.displayCount();
        String output = contentStream.toString();
        assertEquals("0", output);
        contentStream.reset();
        list.insertFirst(1);
        list.displayCount();
        output = contentStream.toString();
        assertEquals("1", output);
        contentStream.reset();
        list.deleteLast();
        list.displayCount();
        output = contentStream.toString();
        assertEquals("0", output);
        contentStream.reset();
        System.setOut(originalOut);
    }
}
