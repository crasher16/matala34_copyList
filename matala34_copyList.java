package ex1;
import unit4.collectionsLib.Node;

public class matala34_copyList {
    
    // Exercise 34: Copy a linked list of strings
    // Creates a new list with same values
	// By: Idan Dror
	
    public static Node<String> copyList(Node<String> head) {
        // Empty list
        if (head == null)
            return null;
        
        // Create first node of new list
        Node<String> newHead = new Node<>(head.getValue());
        Node<String> newTail = newHead;
        Node<String> current = head.getNext();
        
        // Copy rest of the nodes
        while (current != null) {
            Node<String> newNode = new Node<>(current.getValue());
            newTail.setNext(newNode);
            newTail = newNode;
            current = current.getNext();
        }
        
        return newHead;
    }
    
    // ---------- helper methods ----------
    public static void printList(Node<String> head) {
        Node<String> tmp = head;
        System.out.print("[");
        while (tmp != null) {
            System.out.print(tmp.getValue());
            if (tmp.getNext() != null)
                System.out.print(", ");
            tmp = tmp.getNext();
        }
        System.out.println("]");
    }
    
    public static Node<String> createList(String[] arr) {
        if (arr.length == 0)
            return null;
        
        Node<String> head = new Node<>(arr[0]);
        Node<String> tmp = head;
        
        for (int i = 1; i < arr.length; i++) {
            tmp.setNext(new Node<>(arr[i]));
            tmp = tmp.getNext();
        }
        return head;
    }
    
    // -------------------- main tests --------------------
    public static void main(String[] args) {
        System.out.println("====================================");
        System.out.println("Exercise 34: Copy List");
        System.out.println("====================================");
        System.out.println();
        
        // Test 1: Regular list
        System.out.println("Test 1: [\"Hello\", \"World\", \"Java\"]");
        Node<String> h1 = createList(new String[]{"Hello", "World", "Java"});
        System.out.print("Original: ");
        printList(h1);
        Node<String> copy1 = copyList(h1);
        System.out.print("Copy:     ");
        printList(copy1);
        System.out.println("Same reference? " + (h1 == copy1)); // false
        System.out.println();
        
        // Test 2: Single element
        System.out.println("Test 2: [\"Solo\"]");
        Node<String> h2 = createList(new String[]{"Solo"});
        System.out.print("Original: ");
        printList(h2);
        Node<String> copy2 = copyList(h2);
        System.out.print("Copy:     ");
        printList(copy2);
        System.out.println("Same reference? " + (h2 == copy2)); // false
        System.out.println();
        
        // Test 3: Empty list
        System.out.println("Test 3: []");
        Node<String> h3 = null;
        System.out.print("Original: ");
        printList(h3);
        Node<String> copy3 = copyList(h3);
        System.out.print("Copy:     ");
        printList(copy3);
        System.out.println();
        
        // Test 4: List with duplicates
        System.out.println("Test 4: [\"A\", \"B\", \"A\", \"C\"]");
        Node<String> h4 = createList(new String[]{"A", "B", "A", "C"});
        System.out.print("Original: ");
        printList(h4);
        Node<String> copy4 = copyList(h4);
        System.out.print("Copy:     ");
        printList(copy4);
        System.out.println();
        
        // Test 5: Verify independence
        System.out.println("Test 5: Verify lists are independent");
        Node<String> h5 = createList(new String[]{"X", "Y", "Z"});
        System.out.print("Original before: ");
        printList(h5);
        Node<String> copy5 = copyList(h5);
        System.out.print("Copy before:     ");
        printList(copy5);
        
        // Modify original
        h5.setValue("CHANGED");
        System.out.print("Original after change: ");
        printList(h5);
        System.out.print("Copy after change:     ");
        printList(copy5);
        System.out.println("Copy unchanged? " + copy5.getValue().equals("X")); // true
    }
}
