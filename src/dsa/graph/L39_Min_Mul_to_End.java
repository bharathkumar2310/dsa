package dsa.graph;

import java.util.*;

class L_39_Min_Mul_to_End {

    class Pair {
        int level;
        int value;

        Pair(int level, int value) {
            this.level = level;
            this.value = value;
        }
    }
    public int minSteps(int[] arr, int start, int end) {
        // code here

        if(start == end) {
            return 0;
        }

        int[] dis =   new int[1000];
        Arrays.fill(dis, (int)1e9);
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(0, start %1000));

        while(!q.isEmpty()) {
            Pair pair = q.poll();
            int level = pair.level;
            int value = pair.value;

            for(int i=0; i<arr.length; i++) {
                int level1 = level + 1;
                int value1 = (value * arr[i]) % 1000;
                if(value1 == end) {
                    return level1;
                }
                if(dis[value1] > level1) {
                    q.add(new Pair(level1, value1));
                    dis[value1] = level1;
                }

            }

        }

        return dis[end] == (int)1e9 ? -1 : dis[end];

    }
}

// TC : O(n * 1000) where n is the length of the array, since we are exploring all possible multiplications for each value up to 1000.
// SC : O(1000) for the distance array and the queue, which can hold at most 1000 elements (the number of unique values modulo 1000).
