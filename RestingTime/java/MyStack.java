import java.util. ArrayList;
public class MyStack {
    private ArrayList<Integer> stack = new ArrayList<>();

    public boolean isStackEmpty() {
        return stack.size() == 0;
    }

    public void push(int num){
        stack.add(num);
    }

    public int pop() {
        if(isStackEmpty()){
            System.out.println("Stack is empty");
        }
        return stack.remove(stack.size() -1);
    }

    public int peek() {
        if(isStackEmpty()){

        }
        return stack.get(stack.size() -1);
    }

    public int search(int position) {
        position = 1;
        for(int index = stack.size()-1; index >=0;index--){
            if(stack.get(index) == position){
            }
            position++;
        }
        return 1;
    }
}


