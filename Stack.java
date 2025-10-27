public class Stack<T> {
    private LinkedList<T> list;
    public boolean isEmpty() {
        return false;
    }
    
    public Stack() {
        list = new LinkedList<>();
    }
    public void display() {
        list.display();
    }

   
    public void push(T item) {
        list.insertFirst(item); 
    }

    public T pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty!");
            return null;
        }
        T topItem = peek();
        list.deleteFirst();
        return topItem;
    }

    public T peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty!");
            return null;
        }

        try {
            java.lang.reflect.Field headField = list.getClass().getDeclaredField("head");
            headField.setAccessible(true);
            Object head = headField.get(list);
            if (head == null) return null;

            java.lang.reflect.Field dataField = head.getClass().getDeclaredField("data");
            dataField.setAccessible(true);
            return (T) dataField.get(head);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}


