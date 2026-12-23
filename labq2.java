package lab;
import java.util.Scanner;
public class labq2 {
    
    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }
    static Node insertAtBeginning(Node head, int x) {
        Node newNode = new Node(x);

        if (head == null) {
            return newNode;
        }

        newNode.next = head;
        head.prev = newNode;
        return newNode;
    } 

    static Node insertAtEnd(Node head, int y) {
        Node newNode = new Node(y);

        if (head == null) {
            return newNode;
        }

        Node tail = head;
        while (tail.next != null) {
            tail = tail.next;
        }

        tail.next = newNode;
        newNode.prev = tail;
        return head;
    }


    static void printForward(Node head) {
        Node curr = head;
        while (curr != null) {
            System.out.print(curr.data);
            if (curr.next != null) {
                System.out.print(" ");
            }
            curr = curr.next;
        }
        System.out.println();
    }


    static void printBackward(Node head) {
        if (head == null) {
            System.out.println();
            return;
        }

        Node tail = head;
        while (tail.next != null) {
            tail = tail.next;
        }

        Node curr = tail;
        while (curr != null) {
            System.out.print(curr.data);
            if (curr.prev != null) {
                System.out.print(" ");
            }
            curr = curr.prev;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) {
            return;
        }
        int n = sc.nextInt();

        Node head = null;
        for (int i = 0; i < n; i++) {
            int val = sc.nextInt();
            head = insertAtEnd(head, val);
        }

        int x = sc.nextInt();
        int y = sc.nextInt();

        head = insertAtBeginning(head, x);
        head = insertAtEnd(head, y);

        printForward(head);
        printBackward(head);

        sc.close();
    }
}
    

