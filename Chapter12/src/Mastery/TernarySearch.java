package Mastery;

public class TernarySearch {

    public static int ternarySearch(int[] items, int start, int end, int goal) {

        int point1, point2;

        if (start > end) {
            return(-1);
        } else {

            point1 = start + (end - start) / 3;
            point2 = start + 2 * (end - start) / 3;

            if (goal == items[point1]) {
                return(point1);
            } else if (goal < items[point1]) {
                return(ternarySearch(items, start, point1 - 1, goal));
            } else if (goal == items[point2]) {
                return(point2);
            } else if (goal < items[point2]) {
                return(ternarySearch(items, point1 + 1, point2 - 1, goal));
            } else {
                return(ternarySearch(items, point2 + 1, end, goal));
            }
        }
    }

    public static void main(String[] args) {

        int[] numbers = {2, 5, 8, 12, 16, 19, 23, 27, 31};

        int result = ternarySearch(numbers, 0, numbers.length - 1, 23);

        if (result == -1) {
            System.out.println("Number not found.");
        } else {
            System.out.println("Number found at index: " + result);
        }
    }
}
