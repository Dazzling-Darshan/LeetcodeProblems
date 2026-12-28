class Node {
    int row, col, steps;

    Node(int row, int col, int steps) {
        this.row = row;
        this.col = col;
        this.steps = steps;
    }
}

class Solution {
    public int[][] highestPeak(int[][] isWater) {

        int m = isWater.length;
        int n = isWater[0].length;

        int[][] visited = new int[m][n];
        int[][] height = new int[m][n];

        Queue<Node> q = new LinkedList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (isWater[i][j] == 1) {
                    visited[i][j] = 1;
                    q.add(new Node(i, j, 0));
                }
            }
        }

        int[] delRow = {1, 0, -1, 0};
        int[] delCol = {0, -1, 0, 1};

        while (!q.isEmpty()) {

            Node node = q.poll();

            int row = node.row;
            int col = node.col;
            int steps = node.steps;

            height[row][col] = steps;

            for (int i = 0; i < 4; i++) {

                int nRow = row + delRow[i];
                int nCol = col + delCol[i];

                if (nRow >= 0 && nRow < m &&
                    nCol >= 0 && nCol < n &&
                    visited[nRow][nCol] == 0) {

                    visited[nRow][nCol] = 1;

                    q.add(new Node(nRow, nCol, steps + 1));
                }
            }
        }

        return height;
    }
}