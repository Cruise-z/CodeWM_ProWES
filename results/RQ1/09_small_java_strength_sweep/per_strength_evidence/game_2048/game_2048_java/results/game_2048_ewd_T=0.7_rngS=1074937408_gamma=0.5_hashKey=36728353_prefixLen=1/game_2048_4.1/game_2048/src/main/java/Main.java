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

                        MoveInfo nextMove = getNextMovePosition(r, c, dir, false);

                        if (!nextMove.equals(new MoveInfo(-1, -1))) {
                            boardChanged |= mergeOrMoveTile(r, c, nextMove);
                        } else {
                            nextMove = getNextMovePosition(r, c, dir, true);

                            if (!nextMove.equals(new MoveInfo(-1, -1))) {
                                moveOnlyTile(r, c, nextMove);
                                boardChanged |= true;
                            }
                        }
                    }
                }
            }
            return boardChanged;
        }

        private MoveInfo getNextMovePosition(int row, int col, Direction dir, boolean allowMerge) {
            if (allowMerge) {
                switch (dir) {
                    case LEFT:
                        if (isValidMove(row, col - 1)) {
                            if (board[row][col - 1] == 0) return new MoveInfo(row, col - 1);
                            else return board[row][col - 1] == board[row][col] ? new MoveInfo(row, col - 1) : null;
                        } else return null;

                    case RIGHT:
                        if (isValidMove(row, col + 1)) {
                            if (board[row][col + 1] == 0) return new MoveInfo(row, col + 1);
                            else return board[row][col + 1] == board[row][col] ? new MoveInfo(row, col + 1) : null;
                        } else return null;

                    case UP:
                        if (isValidMove(row - 1, col)) {
                            if (board[row - 1][col] == 0) return new MoveInfo(row - 1, col);
                            else return board[row - 1][col] == board[row][col] ? new MoveInfo(row - 1, col) : null;
                        } else return null;

                    case DOWN:
                        if (isValidMove(row + 1, col)) {
                            if (board[row + 1][col] == 0) return new MoveInfo(row + 1, col);
                            else return board[row + 1][col] == board[row][col] ? new MoveInfo(row + 1, col) : null;
                        } else return null;

                    default:
                        return null;
                }
            } else {
                switch (dir) {
                    case LEFT:
                        return isValidMove(row, col - 1) ? board[row][col - 1] == 0 ? new MoveInfo(row, col - 1) : null : null;

                    case RIGHT:
                        return isValidMove(row, col + 1) ? board[row][col + 1] == 0 ? new MoveInfo(row, col + 1) : null : null;

                    case UP:
                        return isValidMove(row - 1, col) ? board[row - 1][col] == 0 ? new MoveInfo(row - 1, col) : null : null;

                    case DOWN:
                        return isValidMove(row + 1, col) ? board[row + 1][col] == 0 ? new MoveInfo(row + 1, col) : null : null;

                    default:
                        return null;
                }
            }
        }

        private boolean isValidMove(int row, int col) {
            if (row >= 0 && col >= 0 && row < BOARD_SIZE && col < BOARD_SIZE) return true;
            else return false;
        }

        private boolean mergeOrMoveTile(int currentRow, int currentCol, MoveInfo nextMovePosition) {
            if (!isValidMove(nextMovePosition.getRow(), nextMovePosition.getCol())) {
                throw new IndexOutOfBoundsException(
                        "Invalid next move position: (" + nextMovePosition.getRow() + "," + nextMovePosition.getCol() + ")");
            } else if (!canTileMove(currentRow, currentCol))
                throw new IllegalStateException(
                        "Cannot perform move on tile: (" + currentRow + "," + currentCol + ") to (" + nextMovePosition.getRow()
                                + ","
                                + nextMovePosition.getCol() + ")");

            if (board[currentRow][currentCol] == board[nextMovePosition.getRow()][nextMovePosition.getCol()]) {  // merge tiles if same value
                board[nextMovePosition.getRow()][nextMovePosition.getCol()] += board[currentRow][currentCol];
                board[currentRow][currentCol] = 0;

                score += board[nextMovePosition.getRow()][nextMovePosition.getCol()];

                return true;    // board changed
            } else {  // move to empty cell
                moveOnlyTile(currentRow, currentCol, nextMovePosition);

                return true;    // board changed
            }
        }

        private void moveOnlyTile(int currentRow, int currentCol, MoveInfo nextMovePosition) {
            if (!isValidMove(nextMovePosition.getRow(), nextMovePosition.getCol()))
                throw new IndexOutOfBoundsException(
                        "Invalid next move position: (" + nextMovePosition.getRow() + "," + nextMovePosition.getCol() + ")");

            if (board[currentRow][currentCol] == 0)
                throw new IllegalStateException(
                        "Cannot perform move on tile: (" + currentRow + "," + currentCol + ") to (" + nextMovePosition.getRow()
                                + ","
                                + nextMovePosition.getCol() + ") since current tile is zero.");

            if (board[nextMovePosition.getRow()][nextMovePosition.getCol()] != 0)
                throw new IllegalStateException(
                        "Cannot perform move on tile: (" + currentRow + "," + currentCol + ") to (" + nextMovePosition.getRow()
                                + ","
                                + nextMovePosition.getCol() + ") since destination tile is not zero.");

            // move and replace
            board[nextMovePosition.getRow()][nextMovePosition.getCol()] = board[currentRow][currentCol];
            // set previous position to zero
            board[currentRow][currentCol] = 0;

            // return true;    // board changed
        }

        private class MoveInfo {
            private final int row;
            private final int col;

            MoveInfo(int row, int col) {
                this.row = row;
                this.col = col;
            }

            @Override
            public String toString() {
                return "[" + row + ", " + col + "]";
            }

            @Override
            public int hashCode() {
                final int prime = 31;
                int result = 1;
                result = prime * result + row;
                result = prime * result + col;
                return result;
            }

            @Override
            public boolean equals(Object obj) {
                if (this == obj) return true;
                if (obj == null) return false;
                if (!(obj instanceof MoveInfo))
                    return false;
                MoveInfo other = (MoveInfo) obj;

                if (this.row != other.getRow())
                    return false;
                if (this.col != other.getCol())
                    return false;

                return true;
            }

            public int getRow() {
                return row;
            }

            public int getCol() {
                return col;
            }
        }
    }

    public enum Direction { UP, DOWN, LEFT, RIGHT }
}