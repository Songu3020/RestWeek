import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.*;

class MyStackTest {

    MyStack stack;
    @BeforeEach
    void setUp() {
        stack = new MyStack();
    }

    @Test
    void testThatStackExist() {
        assertNotNull(stack);
    }

    @Test
    void testThatStackIsEmptyWhenCreated(){
        assertTrue(stack.isStackEmpty());
    }
    @Test
    void testThatPushWorks_WhenIPush20_ThePushReturn20(){
        assertTrue(stack.isStackEmpty());
        stack.push(20);
    }

    @Test
    void testThatStackContains20_14_WhenIPush34_ItShouldReturn34AtTheTop() {
        stack.push(20);
        stack.push(14);
        stack.push(23);
        assertEquals(23,stack.pop());

    }
    @Test
    void testThatStackContains10_14_23_WhenIPeek_TheElementAtTheReturn(){
        stack.push(10);
        stack.push(14);
        stack.push(23);
        assertEquals(23,stack.peek());
    }
    @Test
    void testTHatStackContains10_14_50_WhenISearch50_TheElementAtTheReturnMinusOne(){
        stack.push(10);
        stack.push(14);
        stack.push(50);
        assertEquals(1,stack.search(50));
    }


}