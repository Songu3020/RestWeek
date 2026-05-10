package DiaryApp;
import java.util.ArrayList;

public class Diary {
    private String userName;
    private String passWord;
    private boolean isLocked = true;
    private ArrayList<Entry> entries = new ArrayList<>();

    public Diary(String userName, String passWord) {
        this.userName = userName;
        this.passWord = passWord;
    }
    public String getUserName(){
        return this.userName;

    }

    public boolean isLocked() {
        return isLocked;

    }
    public boolean unLockDiary(String userPassword){
        if(this.passWord.equalsIgnoreCase(userPassword)){
            return this.isLocked = false;
        }
        return this.isLocked = true;
    }
    public void createEntry(int id, String title,String body) {

        if (this.isLocked) {
            throw new IllegalStateException("Diary is locked");
        }


        entries.add(new Entry(id,title,body));
        }

    public int getNumberOfEntries() {
        return entries.size();
    }

}
