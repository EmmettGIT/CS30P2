package Mastery;

import java.util.ArrayList;

public class SelectionSorts {

    /**
     * Sorts the list of friends by last name using selection sort.
     */
    public static void sortLast(ArrayList list) {
        for (int i = 0; i < list.size() - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < list.size(); j++) {
                Friend f1 = (Friend) list.get(minIndex);
                Friend f2 = (Friend) list.get(j);
                if (f1.compareToLastName(f2) > 0) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                Object temp = list.get(i);
                list.set(i, list.get(minIndex));
                list.set(minIndex, temp);
            }
        }
    }

    /**
     * Sorts the list of friends by first name using selection sort.
     */
    public static void sortFirst(ArrayList list) {
        for (int i = 0; i < list.size() - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < list.size(); j++) {
                Friend f1 = (Friend) list.get(minIndex);
                Friend f2 = (Friend) list.get(j);
                if (f1.compareToFirstName(f2) > 0) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                Object temp = list.get(i);
                list.set(i, list.get(minIndex));
                list.set(minIndex, temp);
            }
        }
    }
}