
import java.util.*;

class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {

        // 1. Create adjacency list
        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }

        // 2. Calculate indegree and build graph
        int[] indegree = new int[numCourses];

        for (int[] p : prerequisites) {
            int a = p[0];
            int b = p[1];

            graph.get(b).add(a);
            indegree[a]++;
        }

        // 3. Add courses with indegree 0
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) {
                q.offer(i);
            }
        }

        // 4. BFS
        int completed = 0;

        while (!q.isEmpty()) {
            int course = q.poll();
            completed++;

            for (int next : graph.get(course)) {
                indegree[next]--;

                if (indegree[next] == 0) {
                    q.offer(next);
                }
            }
        }

        // 5. Check if all courses are completed
        return completed == numCourses;
    }
}
