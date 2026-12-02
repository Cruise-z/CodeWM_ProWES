import java.util.ArrayList;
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
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (hasEmptyCell()) {
                return false;
            }
            return !canMove(Direction.UP) && !canMove(Direction.DOWN) &&
                   !canMove(Direction.LEFT) && !canMove(Direction.RIGHT);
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
                board[cell[0]][cell[1]] = (rng.nextInt(10) == 0) ? 4 : 2;
            }
        }

        private boolean hasEmptyCell() {
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMove(Direction dir) {
            int[][] tempBoard = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, tempBoard[i], 0, 4);
            }
            Game tempGame = new Game();
            tempGame.board = tempBoard;
            tempGame.spawnEnabled = false;
            return tempGame.move(dir);
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int[] column = new int[4];
                for (int r = 0; r < 4; r++) {
                    column[r] = board[r][c];
                }
                int[] mergedColumn = merge(column);
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] != mergedColumn[r]) {
                        changed = true;
                    }
                    board[r][c] = mergedColumn[r];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int[] column = new int[4];
                for (int r = 0; r < 4; r++) {
                    column[3 - r] = board[r][c];
                }
                int[] mergedColumn = merge(column);
                for (int r = 0; r < 4; r++) {
                    if (board[3 - r][c] != mergedColumn[r]) {
                        changed = true;
                    }
                    board[3 - r][c] = mergedColumn[r];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int[] row = new int[4];
                System.arraycopy(board[r], 0, row, 0, 4);
                int[] mergedRow = merge(row);
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] != mergedRow[c]) {
                        changed = true;
                    }
                    board[r][c] = mergedRow[c];
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int[] row = new int[4];
                for (int c = 0; c < 4; c++) {
                    row[3 - c] = board[r][c];
                }
                int[] mergedRow = merge(row);
                for (int c = 0; c < 4; c++) {
                    if (board[r][3 - c] != mergedRow[c]) {
                        changed = true;
                    }
                    board[r][3 - c] = mergedRow[c];
                }
            }
            return changed;
        }

        private int[] merge(int[] tiles) {
            List<Integer> nonZeroTiles = new ArrayList<>();
            for (int tile : tiles) {
                if (tile != 0) {
                    nonZeroTiles.add(tile);
                }
            }
            int[] mergedTiles = new int[4];
            int index = 0;
            for (int i = 0; i < nonZeroTiles.size(); i++) {
                int currentTile = nonZeroTiles.get(i);
                if (i < nonZeroTiles.size() - 1 && nonZeroTiles.get(i).equals(nonZeroTiles.get(i + 1))) {
                    currentTile *= 2;
                    score += currentTile;
                    i++;
                }
                mergedTiles[index++] = currentTile;
            }
            return mergedTiles;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}