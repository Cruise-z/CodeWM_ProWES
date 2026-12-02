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
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            int[][] copyBoard = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, copyBoard[i], 0, 4);
            }
            return copyBoard;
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
            if (!isBoardFull()) {
                return false;
            }
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (i < 3 && board[i][j] == board[i + 1][j]) {
                        return false;
                    }
                    if (j < 3 && board[i][j] == board[i][j + 1]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            boolean changed = false;
            switch (dir) {
                case UP:
                    changed = moveUp();
                    break;
                case DOWN:
                    changed = moveDown();
                    break;
                case LEFT:
                    changed = moveLeft();
                    break;
                case RIGHT:
                    changed = moveRight();
                    break;
                default:
                    throw new IllegalArgumentException("Unknown direction");
            }
            if (changed && spawnEnabled) {
                spawnTile();
            }
            return changed;
        }

        public void reset() {
            board = new int[4][4];
            rng.setSeed(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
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

        private void spawnTile() {
            List<int[]> emptyCells = new ArrayList<>();
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        emptyCells.add(new int[]{i, j});
                    }
                }
            }
            if (!emptyCells.isEmpty()) {
                int[] cell = emptyCells.get(rng.nextInt(emptyCells.size()));
                int value = (rng.nextInt(10) == 0) ? 4 : 2;
                board[cell[0]][cell[1]] = value;
            }
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                List<Integer> column = new ArrayList<>();
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] != 0) {
                        column.add(board[r][c]);
                    }
                }
                changed |= merge(column);
                for (int r = 0; r < 4; r++) {
                    board[r][c] = (r < column.size()) ? column.get(r) : 0;
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                List<Integer> column = new ArrayList<>();
                for (int r = 3; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        column.add(board[r][c]);
                    }
                }
                changed |= merge(column);
                Collections.reverse(column);
                for (int r = 0; r < 4; r++) {
                    board[r][c] = (r < column.size()) ? column.get(r) : 0;
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                List<Integer> row = new ArrayList<>();
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] != 0) {
                        row.add(board[r][c]);
                    }
                }
                changed |= merge(row);
                for (int c = 0; c < 4; c++) {
                    board[r][c] = (c < row.size()) ? row.get(c) : 0;
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                List<Integer> row = new ArrayList<>();
                for (int c = 3; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        row.add(board[r][c]);
                    }
                }
                changed |= merge(row);
                Collections.reverse(row);
                for (int c = 0; c < 4; c++) {
                    board[r][c] = (c < row.size()) ? row.get(c) : 0;
                }
            }
            return changed;
        }

        private boolean merge(List<Integer> tiles) {
            if (tiles.size() < 2) {
                return false;
            }
            boolean changed = false;
            for (int i = 0; i < tiles.size() - 1; i++) {
                if (tiles.get(i).equals(tiles.get(i + 1))) {
                    tiles.set(i, tiles.get(i) * 2);
                    tiles.remove(i + 1);
                    score += tiles.get(i);
                    changed = true;
                }
            }
            return changed;
        }

        private boolean isBoardFull() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        return false;
                    }
                }
            }
            return true;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}