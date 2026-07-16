import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        task1(sc);
        task2(sc);
        task3(sc);

        sc.close();
    }

    // Task 1

    public static void task1(Scanner sc) {

        System.out.println("Task 1");

        System.out.print("Enter number of lines: ");
        int n = sc.nextInt();

        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            int d = sc.nextInt();

            ArrayList<Integer> row = new ArrayList<>();

            for (int j = 0; j < d; j++) {
                row.add(sc.nextInt());
            }

            list.add(row);
        }

        System.out.print("Enter number of queries: ");
        int q = sc.nextInt();

        for (int i = 0; i < q; i++) {

            int x = sc.nextInt();
            int y = sc.nextInt();

            if (x <= list.size() && y <= list.get(x - 1).size()) {
                System.out.println(list.get(x - 1).get(y - 1));
            } else {
                System.out.println("ERROR!");
            }
        }
    }

    // Time Complexity: O(n + q)
    // Explanation: Reading all numbers takes O(n), each query is answered in O(1).




    // Task 2

    public static void task2(Scanner sc) {

        System.out.println("\nTask 2");

        System.out.print("Enter list size: ");
        int n = sc.nextInt();

        ArrayList<Integer> list = new ArrayList<>();

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        System.out.print("Enter number of queries: ");
        int q = sc.nextInt();

        for (int i = 0; i < q; i++) {

            String command = sc.next();

            if (command.equals("Insert")) {

                int index = sc.nextInt();
                int value = sc.nextInt();

                list.add(index, value);

            } else if (command.equals("Delete")) {

                int index = sc.nextInt();

                list.remove(index);
            }
        }

        System.out.println("Result:");

        for (int x : list) {
            System.out.print(x + " ");
        }

        System.out.println();
    }

    // Time Complexity: O(n * q)
    // Explanation:Insert and Delete in ArrayList may shift elements,therefore each operation can take O(n).


    // Task 3

    public static void task3(Scanner sc) {

        System.out.println("\nTask 3");

        System.out.print("Enter number of operations: ");
        int n = sc.nextInt();

        Deque<Integer> shelf = new LinkedList<>();

        for (int i = 0; i < n; i++) {

            int command = sc.nextInt();

            if (command == 1) {

                int disk = sc.nextInt();
                shelf.addFirst(disk);

            } else if (command == 2) {

                int disk = sc.nextInt();
                shelf.addLast(disk);

            } else if (command == 3) {

                System.out.println(shelf.removeFirst());

            } else if (command == 4) {

                System.out.println(shelf.removeLast());

            }
        }
    }

    // Time Complexity: O(n)
    // Explanation:Every operation with Dequeworks in constant time O(1).

// Task 4

public static void task4(Scanner sc) {

    System.out.println("\nTask 4");

    Stack<Integer> stack = new Stack<>();

    System.out.print("Enter number of elements: ");
    int n = sc.nextInt();

    System.out.println("Enter elements:");

    for (int i = 0; i < n; i++) {
        stack.push(sc.nextInt());
    }

    reverseStack(stack);

    System.out.println("Reversed stack:");

    while (!stack.isEmpty()) {
        System.out.print(stack.pop() + " ");
    }

    System.out.println();
}

// Time Complexity: O(n²)
// Explanation:Each element is removed and inserted recursively.

public static void reverseStack(Stack<Integer> stack) {

    if (stack.isEmpty()) {
        return;
    }

    int x = stack.pop();

    reverseStack(stack);

    insertBottom(stack, x);
}

public static void insertBottom(Stack<Integer> stack, int x) {

    if (stack.isEmpty()) {
        stack.push(x);
        return;
    }

    int temp = stack.pop();

    insertBottom(stack, x);

    stack.push(temp);
}




// Task 5

public static void task5(Scanner sc) {

    System.out.println("\nTask 5");

    System.out.print("Enter number of students: ");
    int n = sc.nextInt();

    Queue<Integer> students = new LinkedList<>();

    int[] samsa = new int[n];

    System.out.println("Enter students:");

    for (int i = 0; i < n; i++) {
        students.offer(sc.nextInt());
    }

    System.out.println("Enter samsas:");

    for (int i = 0; i < n; i++) {
        samsa[i] = sc.nextInt();
    }

    int index = 0;
    int count = 0;

    while (!students.isEmpty() && count < students.size()) {

        if (students.peek() == samsa[index]) {

            students.poll();
            index++;
            count = 0;

        } else {

            students.offer(students.poll());
            count++;

        }
    }

    System.out.println("Students unable to eat = " + students.size());
}

// Time Complexity: O(n²)
// Explanation:In the worst case students move to the end of the queue many times.



// Task 6

public static void task6(Scanner sc) {

    System.out.println("\nTask 6");

    System.out.print("Enter heap size: ");
    int n = sc.nextInt();

    int[] heap = new int[n];

    System.out.println("Enter elements:");

    for (int i = 0; i < n; i++) {
        heap[i] = sc.nextInt();
    }

    buildMaxHeap(heap);

    System.out.println("Max Heap:");

    for (int x : heap) {
        System.out.print(x + " ");
    }

    System.out.println();
}

// Time Complexity: O(n)
// Explanation:Building heap takes linear time.

public static void buildMaxHeap(int[] arr) {

    for (int i = arr.length / 2 - 1; i >= 0; i--) {
        heapify(arr, arr.length, i);
    }
}

public static void heapify(int[] arr, int n, int i) {

    int largest = i;

    int left = 2 * i + 1;
    int right = 2 * i + 2;

    if (left < n && arr[left] > arr[largest]) {
        largest = left;
    }

    if (right < n && arr[right] > arr[largest]) {
        largest = right;
    }

    if (largest != i) {

        int temp = arr[i];
        arr[i] = arr[largest];
        arr[largest] = temp;

        heapify(arr, n, largest);
    }
}

}


