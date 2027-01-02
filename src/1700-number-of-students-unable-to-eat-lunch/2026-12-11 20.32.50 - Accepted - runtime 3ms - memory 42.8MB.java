import java.util.*;

class Solution {
    public int countStudents(int[] students, int[] sandwiches) {

        Stack<Integer> st = new Stack<>();

        for (int i = sandwiches.length - 1; i >= 0; i--) {
            st.push(sandwiches[i]);
        }

        ArrayList<Integer> list = new ArrayList<>();

        for (int num : students) {
            list.add(num);
        }

        int rotations = 0;

        while (!st.isEmpty() && rotations < list.size()) {

            if (st.peek() == list.get(0)) {
                st.pop();
                list.remove(0);
                rotations = 0;
            } else {
                int n = list.get(0);
                list.remove(0);
                list.add(n);
                rotations++;
            }
        }

        return list.size();
    }
}