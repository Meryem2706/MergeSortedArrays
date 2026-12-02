import java.util.Scanner;

public class Task2 {

    // merges two sorted arrays into one sorted array
    public static int[] merge(int[] list1, int[] list2) {
        int[] result = new int[list1.length + list2.length];
        int i = 0; // index for list1
        int j = 0; // index for list2
        int k = 0; // index for result

        // compare elements and put the smaller one
        while (i < list1.length && j < list2.length) {
            if (list1[i] <= list2[j]) {
                result[k] = list1[i];
                i++;
            } else {
                result[k] = list2[j];
                j++;
            }
            k++;
        }

        // copy remaining items from list1
        while (i < list1.length) {
            result[k] = list1[i];
            i++;
            k++;
        }

        // copy remaining items from list2
        while (j < list2.length) {
            result[k] = list2[j];
            j++;
            k++;
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        // read first list (first input is size)
        System.out.print("Enter list1: ");
        int size1 = scan.nextInt();
        int[] list1 = new int[size1];
        for (int i = 0; i < size1; i++) {
            list1[i] = scan.nextInt();
        }

        // read second list
        System.out.print("Enter list2: ");
        int size2 = scan.nextInt();
        int[] list2 = new int[size2];
        for (int i = 0; i < size2; i++) {
            list2[i] = scan.nextInt();
        }

        int[] merged = merge(list1, list2);

        // print result
        System.out.print("The merged list is ");
        for (int val : merged) {
            System.out.print(val + " ");
        }
        System.out.println();

        scan.close();
    }
}