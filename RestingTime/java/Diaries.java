package DiaryApp;
import java.util.ArrayList;

public class Diaries {
    private ArrayList<Diary> collectionOfDiary = new ArrayList<>();

    public ArrayList<Diary>getDiaries(){
        return collectionOfDiary;
    }
    public void add(String userName, String password){
        collectionOfDiary.add(new Diary(userName,password));
    }
}
