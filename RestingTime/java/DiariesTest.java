package DiaryApp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import static org.junit.jupiter.api.Assertions.*;

public class DiariesTest {
    private Diaries diaries;
    @BeforeEach
    void setUp(){
        diaries = new Diaries();
    }

    @Test
    void testThatDiariesExists(){
        assertNotNull(diaries);
    }

    @Test
    void testThatDiariesIsEmptyAtWhenCreated(){
        assertTrue(diaries.getDiaries().isEmpty());
    }
    @Test
    void testThatIsEmptyWhenCreated_WhenUserNameAndPassWordIsAdded(){
        assertTrue(diaries.getDiaries().isEmpty());
        diaries.add("karma","p7410");
        assertEquals(1,diaries.getDiaries().size());
    }

        }




