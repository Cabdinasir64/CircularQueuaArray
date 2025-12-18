import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Size Array: ");
        System.out.print("");
        int SizeArray = input.nextInt();

        CircularArray<Integer> queue = new CircularArray<>(SizeArray);
        System.out.println("Before removing");
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.display();
        System.out.println("the element i remove");
        int out = queue.dequeue();
        System.out.println(out);
        System.out.println(" ");
        System.out.println("After removing");
        queue.display();
        System.out.println("Search correct element");
        queue.ElementSearch(20);
        System.out.println(" ");
        System.out.println("Search incorrect element");
        queue.ElementSearch(14);





    }
}
