import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

## src/main/java/Main.java
public class Main {

    public static void main(String[] args) {
        new Game();
    }

    public static class Game {

        private final int BOARD_SIZE = 4;
        private final long DEFAULT_SEED = 123456789L;
        private final Random rng = new Random(DEFAULT_SEED);
        private final int[][] board = new int[BOARD_SIZE][BOARD_SIZE];
        private int score;
        private boolean spawnEnabled;

        public Game() {
            reset();
        }

        public int[][] getBoard() {
            // Return a deep copy of the board to prevent external modification
            int[][] copyBoard = new int[BOARD_SIZE][BOARD_SIZE];
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(board[r], 0, copyBoard[r], 0, BOARD_SIZE);
            }
            return copyBoard;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (!isFullBoard()) {
                return false;
            }
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (canTileMove(r, c)) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            boolean boardChanged = moveTiles(dir);
            if (boardChanged && spawnEnabled) {
                spawnTile();
            }
            return boardChanged;
        }

        public void reset() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                Arrays.fill(board[r], 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(DEFAULT_SEED);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            List<Integer> emptyCells = new ArrayList<>();
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        emptyCells.add(r * BOARD_SIZE + c);
                    }
                }
            }
            if (!emptyCells.isEmpty()) {
                int index = rng.nextInt(emptyCells.size());
                int value = (rng.nextInt(10) == 0) ? 4 : 2;
                int rc = emptyCells.get(index);
                board[rc / BOARD_SIZE][rc % BOARD_SIZE] = value;
            }
        }

        private boolean isFullBoard() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean canTileMove(int row, int col) {
            if (board[row][col] == 0) return true;
            if (col > 0 && board[row][col - 1] == board[row][col]) return true;
            if (col < BOARD_SIZE - 1 && board[row][col + 1] == board[row][col]) return true;
            if (row > 0 && board[row - 1][col] == board[row][col]) return true;
            if (row < BOARD_SIZE - 1 && board[row + 1][col] == board[row][col]) return true;
            return false;
        }

        private boolean moveTiles(Direction dir) {
            boolean boardChanged = false;
            for (int iteration = 0; iteration < BOARD_SIZE; iteration++) {
                for (int r = 0; r < BOARD_SIZE; r++) {
                    for (int c = 0; c < BOARD_SIZE; c++) {
                        if (board[r][c] == 0) continue;

                        MoveResult result = moveTile(r, c, dir, false);

                        if (!result.moved) continue;

                        if (result.mergedValue != 0) {
                            board[r][result.newCol][result.newRow] = result.mergedValue;
                        } else {
                            board[r][result.newCol][result.newRow] = board[r][c];
                        }
                        board[r][c] = 0;

                        boardChanged = true;
                        if (result.mergedValue != 0) score += result.mergedValue;

                    }
                }
            }
            return boardChanged;
        }

        private MoveResult moveTile(int row, int col, Direction dir, boolean checkOnly) {
            MoveResult result = new MoveResult(row, col);

            if (!isValidPosition(row, col)) {
                throw new IndexOutOfBoundsException("Tile position is invalid");
            }

            if (!canTileMove(row, col)) {
                result.moved = false;
            } else {
                switch (dir) {
                    case LEFT:
                        result = moveLeft(row, col, checkOnly);
                        break;
                    case RIGHT:
                        result = moveRight(row, col, checkOnly);
                        break;
                    case UP:
                        result = moveUp(row, col, checkOnly);
                        break;
                    case DOWN:
                        result = moveDown(row, col, checkOnly);
                        break;
                    default:
                        throw new IllegalArgumentException("Unexpected direction: " + dir.name());
                }
            }

            return result;
        }

        private MoveResult moveLeft(int row, int col, boolean checkOnly) {
            for (int targetCol = 0; targetCol < BOARD_SIZE; targetCol++) {
                if (targetCol == col && !checkOnly) continue;

                if (!isValidPosition(row, targetCol) || board[row][targetCol] == 0) continue;

                if (!checkOnly && board[row][col] == board[row][targetCol]) {
                    result.mergedValue = board[row][col] + board[row][col];
                    result.newCol = targetCol;
                    result.newRow = row;
                    result.moved = true;
                    return result;
                }

                if (!checkOnly) {
                    result.newCol = targetCol - 1;
                    result.newRow = row;
                    result.moved = true;
                    return result;
                }

                break; // No need to check further for a potential merge or shift
            }

            if (!checkOnly) {
                result.newCol = BOARD_SIZE - 1;
                result.newRow = row;
                result.moved = true;
            } else if (!canTileMove(row, col)) {
                result.moved = false;
            } else {
                result.newCol = BOARD_SIZE - 1;
                result.newRow = row;
            }

            return result;
        }

        private MoveResult moveRight(int row, int col, boolean checkOnly) {
            for (int targetCol = BOARD_SIZE - 1; targetCol >= 0; targetCol--) {
                if (targetCol == col && !checkOnly) continue;

                if (!isValidPosition(row, targetCol) || board[row][targetCol] == 0) continue;

                if (!checkOnly && board[row][col] == board[row][targetCol]) {
                    result.mergedValue = board[row][col] + board[row][col];
                    result.newCol = targetCol;
                    result.newRow = row;
                    result.moved = true;
                    return result;
                }

                if (!checkOnly) {
                    result.newCol = targetCol + 1;
                    result.newRow = row;
                    result.moved = true;
                    return result;
                }

                break; // No need to check further for a potential merge or shift
            }

            if (!checkOnly) {
                result.newCol = 0;
                result.newRow = row;
                result.moved = true;
            } else if (!canTileMove(row, col)) {
                result.moved = false;
            } else {
                result.newCol = 0;
                result.newRow = row;
            }

            return result;
        }

        private MoveResult moveUp(int row, int col, boolean checkOnly) {
            for (int targetRow = 0; targetRow < BOARD_SIZE; targetRow++) {
                if (targetRow == row && !checkOnly) continue;

                if (!isValidPosition(targetRow, col) || board[targetRow][col] == 0) continue;

                if (!checkOnly && board[row][col] == board[targetRow][col]) {
                    result.mergedValue = board[row][col] + board[row][col];
                    result.newRow = targetRow;
                    result.newCol = col;
                    result.moved = true;
                    return result;
                }

                if (!checkOnly) {
                    result.newRow = targetRow - 1;
                    result.newCol = col;
                    result.moved = true;
                    return result;
                }

                break; // No need to check further for a potential merge or shift
            }

            if (!checkOnly) {
                result.newRow = BOARD_SIZE - 1;
                result.newCol = col;
                result.moved = true;
            } else if (!canTileMove(row, col)) {
                result.moved = false;
            } else {
                result.newRow = BOARD_SIZE - 1;
                result.newCol = col;
            }

            return result;
        }

        private MoveResult moveDown(int row, int col, boolean checkOnly) {
            for (int targetRow = BOARD_SIZE - 1; targetRow >= 0; targetRow--) {
                if (targetRow == row && !checkOnly) continue;

                if (!isValidPosition(targetRow, col) || board[targetRow][col] == 0) continue;

                if (!checkOnly && board[row][col] == board[targetRow][col]) {
                    result.mergedValue = board[row][col] + board[row][col];
                    result.newRow = targetRow;
                    result.newCol = col;
                    result.moved = true;
                    return result;
                }

                if (!checkOnly) {
                    result.newRow = targetRow + 1;
                    result.newCol = col;
                    result.moved = true;
                    return result;
                }

                break; // No need to check further for a potential merge or shift
            }

            if (!checkOnly) {
                result.newRow = 0;
                result.newCol = col;
                result.moved = true;
            } else if (!canTileMove(row, col)) {
                result.moved = false;
            } else {
                result.newRow = 0;
                result.newCol = col;
            }

            return result;
        }

        private boolean isValidPosition(int row, int col) {
            return (row >= 0 && col >= 0 && row < BOARD_SIZE && col < BOARD_SIZE);
        }

        private class MoveResult {
            public int newCol;
            public int newRow;
            public int mergedValue;
            public boolean moved;

            public MoveResult(int row, int col) {
                this.newCol = col;
                this.newRow = row;
            }
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT;
    }
}