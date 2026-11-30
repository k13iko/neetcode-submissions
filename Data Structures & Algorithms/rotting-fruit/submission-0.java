class Solution {
    public int orangesRotting(int[][] grid) {
        int fresh = 0;
        LinkedList<int[]> queue = new LinkedList<>();

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                // if a fruit is rotten
                if (grid[i][j] == 2) {
                    queue.add(new int[]{i, j});
                } else if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }
        
        int min = 0;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        while (!queue.isEmpty() && fresh > 0) {
            // how many items in this ring
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                int[] curr = queue.poll();

                for (int[] d : dirs) {
                    int newR = curr[0] + d[0];
                    int newC = curr[1] + d[1];

                    if (newR >= 0 && newR < grid.length && newC >= 0 && newC < grid[0].length && grid[newR][newC] == 1) {
                        grid[newR][newC] = 2;
                        fresh--;
                        queue.add(new int[]{newR, newC});
                    }
                }
            }

            min++;
        }

        if (fresh == 0) {
            return min;
        } else {
            return -1;
        }
    }

}
