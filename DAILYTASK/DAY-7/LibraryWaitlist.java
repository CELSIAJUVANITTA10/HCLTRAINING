
import java.util.*;

public class LibraryWaitlist {

    public static void main(String[] args) {

        // 1. ArrayList - Library Catalogue
        ArrayList<String> catalogue = new ArrayList<>();

        catalogue.add("Java Programming");
        catalogue.add("Python Basics");
        catalogue.add("Data Structures");
        catalogue.add("Database Management");

        System.out.println("LIBRARY CATALOGUE:");
        System.out.println(catalogue);


        // 2. LinkedHashSet - Remove duplicates, preserve order
        LinkedHashSet<String> uniqueBooks = new LinkedHashSet<>();

        uniqueBooks.add("Java Programming");
        uniqueBooks.add("Python Basics");
        uniqueBooks.add("Java Programming");
        uniqueBooks.add("Operating Systems");

        System.out.println("\nUNIQUE BOOKS:");
        System.out.println(uniqueBooks);


        // 3. ArrayDeque - Normal Waitlist (FIFO)
        ArrayDeque<String> waitlist = new ArrayDeque<>();

        waitlist.offer("Arun");
        waitlist.offer("Priya");
        waitlist.offer("Kavin");

        System.out.println("\nNORMAL WAITLIST:");
        System.out.println(waitlist);

        System.out.println("Next student: " + waitlist.poll());


        // 4. PriorityQueue - Faculty First
        PriorityQueue<String> priorityWaitlist =
                new PriorityQueue<>(
                    Comparator.comparingInt(
                        request -> request.startsWith("Faculty") ? 1 : 2
                    )
                );

        priorityWaitlist.offer("Student - Arun");
        priorityWaitlist.offer("Faculty - Kumar");
        priorityWaitlist.offer("Student - Priya");
        priorityWaitlist.offer("Faculty - Ravi");

        System.out.println("\nPRIORITY WAITLIST:");

        while (!priorityWaitlist.isEmpty()) {
            System.out.println(priorityWaitlist.poll());
        }


        // 5. Iterator.remove() - Remove overdue books
        ArrayList<String> borrowedBooks = new ArrayList<>();

        borrowedBooks.add("Java Programming");
        borrowedBooks.add("Python Basics - OVERDUE");
        borrowedBooks.add("Data Structures");
        borrowedBooks.add("DBMS - OVERDUE");

        Iterator<String> iterator = borrowedBooks.iterator();

        while (iterator.hasNext()) {
            String book = iterator.next();

            if (book.contains("OVERDUE")) {
                iterator.remove();
            }
        }

        System.out.println("\nBOOKS AFTER REMOVING OVERDUE ITEMS:");
        System.out.println(borrowedBooks);


        // 6. ArrayList vs LinkedList performance
        int size = 100000;

        ArrayList<Integer> arrayList = new ArrayList<>();
        LinkedList<Integer> linkedList = new LinkedList<>();

        // Insert elements at the end
        long start = System.nanoTime();

        for (int i = 0; i < size; i++) {
            arrayList.add(i);
        }

        long arrayInsertTime = System.nanoTime() - start;

        start = System.nanoTime();

        for (int i = 0; i < size; i++) {
            linkedList.add(i);
        }

        long linkedInsertTime = System.nanoTime() - start;


        // Access an element using get(index)
        start = System.nanoTime();
        int arrayValue = arrayList.get(size - 1);
        long arrayGetTime = System.nanoTime() - start;

        start = System.nanoTime();
        int linkedValue = linkedList.get(size - 1);
        long linkedGetTime = System.nanoTime() - start;

        System.out.println("\nPERFORMANCE COMPARISON:");

        System.out.println("ArrayList insertion time: "
                + arrayInsertTime + " ns");

        System.out.println("LinkedList insertion time: "
                + linkedInsertTime + " ns");

        System.out.println("ArrayList get(index) time: "
                + arrayGetTime + " ns");

        System.out.println("LinkedList get(index) time: "
                + linkedGetTime + " ns");

        System.out.println("\nAccessed values: "
                + arrayValue + ", " + linkedValue);
    }
}
