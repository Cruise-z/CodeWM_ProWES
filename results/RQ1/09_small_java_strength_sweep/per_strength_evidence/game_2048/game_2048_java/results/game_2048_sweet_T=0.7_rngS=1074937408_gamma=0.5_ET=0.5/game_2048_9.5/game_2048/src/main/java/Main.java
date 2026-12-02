
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately.
        new Game();
    }

    public static class Game {
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
           (board = new int[4][4]);
            score = 0;
            spawnEnabled = true;
            rng = new Random(123456789L);
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            return deepCopyOfMatrix(board);
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (hasEmptyCells()) {
                return false;
            }
            return !canMovesBeMade();
        }

        public boolean move(Direction dir) {
            switch (dir) {
                case UP:
                    return moveUp();
                case DOWN:
                    return moveDown();
                case LEFT:
                    return moveLeft();
                case RIGHT:
                    return moveRight();
                default:
                    return false;
            }
        }

        public void reset() {
            for (int r = 0; r < 4; r++) {
                Arrays.fill(board[r], 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != 4 || board[0].length != 4) {
                throw new IllegalArgumentException("Board must be 4x4.");
            }
            this.board = deepCopyOfMatrix(board);
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                ArrayList<Integer> list = new ArrayList<>();
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] != 0) {
                        list.add(board[r][c]);
                    }
                }
                if (!moveAndMerge(list)) {
                    continue;
                }
                setNewRow(c, list);
                moved = true;
            }
            if (moved && spawnEnabled) {
                spawnTile();
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                ArrayList<Integer> list = new ArrayList<>();
                for (int r = 3; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        list.add(board[r][c]);
                    }
                }
                if (!moveAndMerge(list)) {
                    continue;
                }
                setNewRow(c, list);
                setNewRow(c, list, 4 - list.size());
                moved = true;
            }
            if (moved && spawnEnabled) {
                spawnTile();
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                ArrayList<Integer> list = new ArrayList<>();
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] != 0) {
                        list.add(board[r][c]);
                    }
                }
                if (!moveAndMerge(list)) {
                    continue;
                }
                setNewRow(r, list, 0);
                moved = true;
            }
            if (moved && spawnEnabled) {
                spawnTile();
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                ArrayList<Integer> list = new ArrayList<>();
                for (int c = 3; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        list.add(board[r][c]);
                    }
                }
                if (!moveAndMerge(list)) {
                    continue;
                }
                setNewRow(r, list, 4 - list.size());
                moved = true;
            }
            if (moved && spawnEnabled) {
                spawnTile();
            }
            return moved;
        }

        private boolean moveAndMerge(List<Integer> list) {
            if (list.size() <= 1) {
                return false;
            }
            for (int i = 0; i < list.size() - 1; i++) {
                if (list.get(i).equals(list.get(i + 1))) {
                    list.set(i, list.get(i) * 2);
                    list.remove(i + 1);
                    score += list.get(i);
                    return true;
                }
            }
            return false;
        }

        private void setNewRow(int index, List<Integer> list) {
            setNewRow(index, list, 0);
        }

        private void setNewRow(int index, List<Integer> list, int fillStart) {
            for (int r = index, i = fillStart; i < 4; r++, i++) {
                if (i < list.size()) {
                    board[r][index] = list.get(i);
                } else {
                    board[r][index] = 0;
                }
            }
        }

        private void spawnedTiles(List<Integer> indices, int numToSpawn) {
            Collections.shuffle(indices, rng);
            for (int i = 0; i < numToSpawn; i++) {
                if (indices.isEmpty()) {
                    break;
                }
                int idx = indices.remove(i);
                setSpawnedTile(idx, (rng.nextInt(10) == 0) ? 4 : 2);
            }
        }

        private void spawnedTiles(int[][] boardState) {
            List<Integer> indices = new ArrayList<>();
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (boardState[r][c] == 0) {
                        indices.add(r * 4 + c);
                    }
                }
            }
            spawnedTiles(indices, 2);
        }

        private void spawnedTiles() {
            spawnedTiles(board);
        }

        private void spawnedTile() {
            List<Integer> indices = new ArrayList<>();
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        indices.add(r * 4 + c);
                    }
                }
            }
            spawnedTiles(indices, 1);
        }

        private void setSpawnedTile(int index, int value) {
            if (value == 0) {
                throw new IllegalArgumentException("Spawned tile must not be zero.");
            }
            if (index < 0 || index >= 16) {
                throw new IllegalArgumentException("Invalid tile index: " + index);
            }
            if (board[index / 4][index % 4] != 0) {
                throw new IllegalArgumentException("Tile already occupied at index: " + index);
            }
            board[index / 4][index % 4] = value;
        }

        private boolean hasEmptyCells() {
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMovesBeMade() {
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    int currentValue = board[r][c];
                    if (r > 0 && board[r - 1][c] == currentValue) || 
                        (r < 3 && board[r + 1][c] == currentValue) ||
                        (c > 0 && board[r][c - 1] == currentValue) ||
                        (c < 3 && board[r][c + 1] == currentValue)) {
                        return true;
                    }
                }
            }
            return false;
        }

        private int[][] deepCopyOfMatrix(int[][] matrix) {
            int[][] copy = new int[matrix.length][matrix[0].length];
            for (int r = 0; r < matrix.length; r++) {
                System.arraycopy(matrix[r], 0, copy[r], 0, matrix[r].length);
            }
            return copy;
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}