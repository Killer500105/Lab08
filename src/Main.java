
public class Lab08 {

    public static void main(String[] args) {
        int n = 100; // You can change this value to test (must be < 1,000,000)

        // Create linked lists
        SinglyLinkedList primesList = new SinglyLinkedList();
        SinglyLinkedList primesWith3List = new SinglyLinkedList();

        // Populate the list with primes from 0 to n
        for (int i = 2; i <= n; i++) {
            if (isPrime(i)) {
                primesList.add(i);
            }
        }

        // Move primes that contain digit '3' into another list
        Node current = primesList.head;
        while (current != null) {
            if (String.valueOf(current.data).contains("3")) {
                primesWith3List.add(current.data);
            }
            current = current.next;
        }

        // Calculate sum of numbers in the second list
        int sum = primesWith3List.sum();

        // Print results
        System.out.println("Prime numbers (0 - " + n + ") that contain digit '3':");
        primesWith3List.printList();
        System.out.println("Sum = " + sum);
    }

    // Helper method to check prime numbers
    private static boolean isPrime(int num) {
        if (num < 2) return false;
        if (num == 2) return true;
        if (num % 2 == 0) return false;
        for (int i = 3; i * i <= num; i += 2) {
            if (num % i == 0) return false;
        }
        return true;
    }

    public static class SinglyLinkedList {
    }
}