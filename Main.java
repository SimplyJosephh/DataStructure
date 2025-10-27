public class Main {
    public static void main(String[] args) {
        System.out.println("=== Testing LinkedList ===");
        LinkedList<Integer> list = new LinkedList<>();

        list.insertFirst(10);
        list.insertLast(20);
        list.insertLast(30);
        list.insertAt(15, 1);

        System.out.print("List after insertions: ");
        list.display(); 

        list.deleteAt(2);
        System.out.print("List after deleting index 2: ");
        list.display(); 

        list.deleteKey(15);
        System.out.print("List after deleting key 15: ");
        list.display(); 

        System.out.println("Find 30: " + list.find(30));
        System.out.println("Is list empty? " + list.isEmpty());

        System.out.println("\n=== Testing Stack ===");
        Stack<Integer> stack = new Stack<>();

        stack.push(100);
        stack.push(200);
        stack.push(300);

        System.out.print("Current Stack: ");
        stack.display(); 

        System.out.println("Peek top: " + stack.peek()); 
        System.out.println("Pop top: " + stack.pop());   

        System.out.print("Stack after pop: ");
        stack.display(); 

        System.out.println("Is stack empty? " + stack.isEmpty());
    }
}
