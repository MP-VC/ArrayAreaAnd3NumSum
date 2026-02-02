//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[] arr = new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7};
        int sum = 4;
        System.out.println("The biggest area is " + Utils.arrayAreaFinder(arr));
        System.out.println("The closest 3 number summation to " + sum + " is " + Utils.threeNumberSummation(arr,sum));
    }
}