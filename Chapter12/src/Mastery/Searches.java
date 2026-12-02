package Mastery;

public class Searches{

	/**
	 * Searches items array for goal
	 * pre: items is sorted from low to high
	 * post: Position of goal has been returned,
	 * or -1 has been returned if goal not found.
	 */
	public static int binarySearch(int[] items, int start, int end, int goal) {

		if (start > end) {
			return(-1);
		} else {
			int mid = (start + end) / 2;
			if (goal == items[mid]) {
				return(mid);
			} else if (goal < items[mid]) {
				return(binarySearch(items, start, mid-1, goal));
			} else {
				return(binarySearch(items, mid+1, end, goal));
			}
		}
	}


	/**
	 * Searches items array for goal
	 * pre: items is sorted from low to high
	 * post: Position of goal has been returned,
	 * or -1 has been returned if goal not found.
	 */
	public static int ternarySearch(int[] items, int start, int end, int goal) {
		int point1, point2;

		if (start > end) {
			return(-1);
		} else {
			point1 = (start + end) / 3;			// 1/3 of the way
			point2 = 2 * (start + end) / 3;		// 2/3 of the way
			if (point2 > end) {
				point2 = end;
			}
			if (goal == items[point1]) {
				return(point1);
			} else if (goal < items[point1]) {
				return(ternarySearch(items, start, point1-1, goal));
			} else if (goal == items[point2]){
				return(point2);
			} else if (goal < items[point2]) {
				return(ternarySearch(items, point1+1, point2-1, goal));
			} else {
				return(ternarySearch(items, point2+1, end, goal));
			}
		}
	}
}