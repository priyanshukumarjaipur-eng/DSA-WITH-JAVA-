class triplet implements Comparable<triplet> {
    double dist;
    int x;
    int y;

    triplet(double dist, int x, int y) {
        this.dist = dist;
        this.x = x;
        this.y = y;
    }
    public int compareTo(triplet t) {
        return Double.compare(this.dist, t.dist);
    }
}
class Solution {
    public int[][] kClosest(int[][] points, int k) {
        int n = points.length;
        int m = points[0].length;
        double dist[] = new double[n];

        for (int i = 0; i < n; i++) {
            double sum = 0;
            for (int j = 0; j < m; j++) {
                sum += Math.pow(points[i][j] - 0, 2);
            }
            dist[i] = Math.sqrt(sum);
        }
        PriorityQueue<triplet> pq = new PriorityQueue<>(Collections.reverseOrder());

        for (int i = 0; i < n; i++) {
            pq.add(new triplet(dist[i], points[i][0], points[i][1]));
            if (pq.size() > k) {
                pq.remove();
            }
        }
        int[][] ans = new int[k][m];
        int idx = 0;
        while (!pq.isEmpty()) {
            triplet curr = pq.remove();
            ans[idx][0] = curr.x;
            ans[idx][1] = curr.y;
            idx++;
        }

        return ans;
    }
}
