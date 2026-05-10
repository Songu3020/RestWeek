package DiaryApp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DiaryTest {
    private Diary diary;

    @BeforeEach
    void setUp(){
        diary = new Diary("banks","p7401");
    }

    @Test
    void testThatEntryExists(){
        assertNotNull(diary);
    }

    @Test
    void testThatDiaryIsCreatedWithNewName_UsernameIsLocked(){
        assertEquals("banks",diary.getUserName());
        assertTrue(diary.isLocked());
    }
    @Test
    void testThatEntryCanBeCreatedWhenDiaryIsUnLocked(){
        diary.unLockDiary("p7401");
        diary.createEntry(1,"My title","My Body");
        assertEquals(1,diary.getNumberOfEntries());
    }
}
