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
            for (int col = 0; col < 4; col++) {
                List<Integer> nonZeroTiles = new ArrayList<>();
                for (int row = 0; row < 4; row++) {
                    if (board[row][col] != 0) {
                        nonZeroTiles.add(board[row][col]);
                    }
                }
                List<Integer> mergedTiles = mergeTiles(nonZeroTiles);
                changed |= !mergedTiles.equals(nonZeroTiles.subList(0, mergedTiles.size()));
                Collections.fill(nonZeroTiles, 0);
                Collections.addAll(nonZeroTiles, mergedTiles);
                for (int row = 0; row < 4; row++) {
                    board[row][col] = nonZeroTiles.get(row);
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                List<Integer> nonZeroTiles = new ArrayList<>();
                for (int row = 3; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        nonZeroTiles.add(board[row][col]);
                    }
                }
                List<Integer> mergedTiles = mergeTiles(nonZeroTiles);
                changed |= !mergedTiles.equals(nonZeroTiles.subList(0, mergedTiles.size()));
                Collections.fill(nonZeroTiles, 0);
                Collections.addAll(nonZeroTiles, mergedTiles);
                for (int row = 0; row < 4; row++) {
                    board[3 - row][col] = nonZeroTiles.get(row);
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                List<Integer> nonZeroTiles = new ArrayList<>();
                for (int col = 0; col < 4; col++) {
                    if (board[row][col] != 0) {
                        nonZeroTiles.add(board[row][col]);
                    }
                }
                List<Integer> mergedTiles = mergeTiles(nonZeroTiles);
                changed |= !mergedTiles.equals(nonZeroTiles.subList(0, mergedTiles.size()));
                Collections.fill(nonZeroTiles, 0);
                Collections.addAll(nonZeroTiles, mergedTiles);
                for (int col = 0; col < 4; col++) {
                    board[row][col] = nonZeroTiles.get(col);
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                List<Integer> nonZeroTiles = new ArrayList<>();
                for (int col = 3; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        nonZeroTiles.add(board[row][col]);
                    }
                }
                List<Integer> mergedTiles = mergeTiles(nonZeroTiles);
                changed |= !mergedTiles.equals(nonZeroTiles.subList(0, mergedTiles.size()));
                Collections.fill(nonZeroTiles, 0);
                Collections.addAll(nonZeroTiles, mergedTiles);
                for (int col = 0; col < 4; col++) {
                    board[row][3 - col] = nonZeroTiles.get(col);
                }
            }
            return changed;
        }

        private List<Integer> mergeTiles(List<Integer> tiles) {
            List<Integer> result = new ArrayList<>();
            for (int i = 0; i < tiles.size(); i++) {
                int currentTile = tiles.get(i);
                if (i < tiles.size() - 1 && tiles.get(i).equals(tiles.get(i + 1))) {
                    result.add(currentTile * 2);
                    score += currentTile * 2;
                    i++; // Skip the next tile as it was merged
                } else {
                    result.add(currentTile);
                }
            }
            return result;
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