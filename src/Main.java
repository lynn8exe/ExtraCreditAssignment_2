import java.util.Scanner;

//I added this code block in case you wanted to be able to enter different input

        /*
        Scanner sc = new Scanner(System.in);

        System.out.print("How many numbers do you want to enter? ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        */

public class Main {
    public static void main(String[] args) {

        int maxVal = Integer.MIN_VALUE;
        int maxVal2 = Integer.MIN_VALUE;
        int minVal = Integer.MAX_VALUE;
        int minVal2 = Integer.MAX_VALUE;

        int[] a = {3,5,12,450,1,1,5,6,23,6,8,9,321,2,3};

        for (int i = 0; i < a.length; i++) {

            // find max Value and 2nd largest
            if (a[i] > maxVal) {
                maxVal2 = maxVal;
                maxVal = a[i];
            } else if (a[i] > maxVal2) {
                maxVal2 = a[i];
            }

            // find min Value and 2nd smallest
            if (a[i] < minVal) {
                minVal2 = minVal;
                minVal = a[i];
            } else if (a[i] < minVal2) {
                minVal2 = a[i];
            }
        }

        System.out.println(minVal + " " + minVal2 + " " + maxVal + " " + maxVal2);
        System.out.println("Ratio = " + ((double)(maxVal + maxVal2) / (minVal + minVal2)));
    }
}
