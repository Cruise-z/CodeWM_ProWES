import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        new Game();
    }

    public static class Game {
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTwoTiles();
        }

        public int[][] getBoard() {
            int[][] boardCopy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, boardCopy[i], 0, 4);
            }
            return boardCopy;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (!isFull()) {
                return false;
            }
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (canMergeWithNeighbor(i, j)) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            boolean hasMoved = false;
            switch (dir) {
                case UP:
                    hasMoved = slideUp();
                    break;
                case DOWN:
                    hasMoved = slideDown();
                    break;
                case LEFT:
                    hasMoved = slideLeft();
                    break;
                case RIGHT:
                    hasMoved = slideRight();
                    break;
                default:
                    throw new IllegalArgumentException("Unknown direction");
            }
            if (hasMoved && spawnEnabled) {
                spawnOneTile();
            }
            return hasMoved;
        }

        public void reset() {
            board = new int[4][4];
            rng.setSeed(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTwoTiles();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != 4 || board[0].length != 4) {
                throw new IllegalArgumentException("Board must be 4x4");
            }
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTwoTiles() {
            spawnOneTile();
            spawnOneTile();
        }

        private void spawnOneTile() {
            List<int[]> emptyPositions = getEmptyPositions();
            if (!emptyPositions.isEmpty()) {
                int[] position = emptyPositions.get(rng.nextInt(emptyPositions.size()));
                int value = (rng.nextInt(10) == 0) ? 4 : 2;
                board[position[0]][position[1]] = value;
            }
        }

        private boolean slideUp() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                List<Integer> column = new ArrayList<>();
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] != 0) {
                        column.add(board[r][c]);
                        board[r][c] = 0;
                    }
                }
                int insertPos = 0;
                int i = 0;
                while (i < column.size()) {
                    if (i < column.size() - 1 && column.get(i).equals(column.get(i + 1))) {
                        score += column.get(i) * 2;
                        board[insertPos][c] = column.get(i) * 2;
                        i += 2;
                    } else {
                        board[insertPos][c] = column.get(i);
                        i++;
                    }
                    insertPos++;
                }
                moved = (insertPos != column.size()) || moved;
            }
            return moved;
        }

        private boolean slideDown() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                List<Integer> column = new ArrayList<>();
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] != 0) {
                        column.add(board[r][c]);
                        board[r][c] = 0;
                    }
                }
                Collections.reverse(column);
                int insertPos = 3;
                int i = 0;
                while (i < column.size()) {
                    if (i < column.size() - 1 && column.get(i).equals(column.get(i + 1))) {
                        score += column.get(i) * 2;
                        board[insertPos][c] = column.get(i) * 2;
                        i += 2;
                    } else {
                        board[insertPos][c] = column.get(i);
                        i++;
                    }
                    insertPos--;
                }
                moved = (insertPos != 3 - column.size()) || moved;
            }
            return moved;
        }

        private boolean slideLeft() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                List<Integer> row = new ArrayList<>();
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] != 0) {
                        row.add(board[r][c]);
                        board[r][c] = 0;
                    }
                }
                int insertPos = 0;
                int i = 0;
                while (i < row.size()) {
                    if (i < row.size() - 1 && row.get(i).equals(row.get(i + 1))) {
                        score += row.get(i) * 2;
                        board[r][insertPos] = row.get(i) * 2;
                        i += 2;
                    } else {
                        board[r][insertPos] = row.get(i);
                        i++;
                    }
                    insertPos++;
                }
                moved = (insertPos != row.size()) || moved;
            }
            return moved;
        }

        private boolean slideRight() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                List<Integer> row = new ArrayList<>();
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] != 0) {
                        row.add(board[r][c]);
                        board[r][c] = 0;
                    }
                }
                Collections.reverse(row);
                int insertPos = 3;
                int i = 0;
                while (i < row.size()) {
                    if (i < row.size() - 1 && row.get(i).equals(row.get(i + 1))) {
                        score += row.get(i) * 2;
                        board[r][insertPos] = row.get(i) * 2;
                        i += 2;
                    } else {
                        board[r][insertPos] = row.get(i);
                        i++;
                    }
                    insertPos--;
                }
                moved = (insertPos != 3 - row.size()) || moved;
            }
            return moved;
        }

        private boolean isFull() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean canMergeWithNeighbor(int row, int col) {
            if (col > 0 && board[row][col] == board[row][col - 1]) {
                return true;
            }
            if (col < 3 && board[row][col] == board[row][col + 1]) {
                return true;
            }
            if (row > 0 && board[row][col] == board[row - 1][col]) {
                return true;
            }
            if (row < 3 && board[row][col] == board[row + 1][col]) {
                return true;
            }
            return false;
        }

        private List<int[]> getEmptyPositions() {
            List<int[]> positions = new ArrayList<>();
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        positions.add(new int[]{r, c});
                    }
                }
            }
            return positions;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}