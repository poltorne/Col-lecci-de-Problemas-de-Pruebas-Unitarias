package merger;

import java.util.ArrayList;
import java.util.List;

public class Merger {

    public List<Integer> mergeSorted(
            List<Integer> list1,
            List<Integer> list2)
            throws IllegalArgumentException {

        validateList(list1);
        validateList(list2);

        List<Integer> result = new ArrayList<>();

        int i = 0;
        int j = 0;

        while (i < list1.size() && j < list2.size()) {

            if (list1.get(i) < list2.get(j)) {
                result.add(list1.get(i));
                i++;
            }
            else if (list1.get(i) > list2.get(j)) {
                result.add(list2.get(j));
                j++;
            }
            else {
                result.add(list1.get(i));
                i++;
                j++;
            }
        }

        while (i < list1.size()) {
            result.add(list1.get(i));
            i++;
        }

        while (j < list2.size()) {
            result.add(list2.get(j));
            j++;
        }

        return result;
    }

    private void validateList(List<Integer> list) {

        if (list == null) {
            throw new IllegalArgumentException("Null list");
        }

        for (int i = 1; i < list.size(); i++) {

            if (list.get(i) <= list.get(i - 1)) {
                throw new IllegalArgumentException("Invalid list");
            }
        }
    }
}