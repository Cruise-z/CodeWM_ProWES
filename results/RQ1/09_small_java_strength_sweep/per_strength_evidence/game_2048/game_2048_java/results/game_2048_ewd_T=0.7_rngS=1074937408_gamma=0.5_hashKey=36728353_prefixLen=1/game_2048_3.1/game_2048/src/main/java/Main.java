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
            // Return a deep copy of the board
            int[][] boardCopy = new int[BOARD_SIZE][BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, boardCopy[i], 0, BOARD_SIZE);
            }
            return boardCopy;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] >= 2048) {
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
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (canTileMove(i, j)) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            boolean boardChanged = false;
            List<TileMove> moves = new ArrayList<>();

            // Determine the order of processing based on direction
            int startRow = 0, endRow = BOARD_SIZE, incRow = 1;
            int startCol = 0, endCol = BOARD_SIZE, incCol = 1;
            if (dir == Direction.UP) {
                endRow = 0;
                incRow = -1;
            } else if (dir == Direction.DOWN) {
                startRow = BOARD_SIZE - 1;
                endRow = -1;
                incRow = -1;
            } else if (dir == Direction.LEFT) {
                endCol = 0;
                incCol = -1;
            } else if (dir == Direction.RIGHT) {
                startCol = BOARD_SIZE - 1;
                endCol = -1;
                incCol = -1;
            }

            for (int row = startRow; row != endRow; row += incRow) {
                for (int col = startCol; col != endCol; col += incCol) {
                    if (board[row][col] == 0) continue;

                    TileMove lastMergedOrShifted = null;
                    for (int stepRow = row, stepCol = col; ; stepRow += incRow, stepCol += incCol) {
                        if (!isValidPosition(stepRow + incRow, stepCol + incCol) || board[stepRow + incRow][stepCol + incCol] == 0) {
                            // Move to empty cell
                            if (!lastMergedOrShiftedMoved(lastMergedOrShifted)) {
                                lastMergedOrShifted = new TileMove(row, col, stepRow, stepCol);
                                moves.add(lastMergedOrShifted);
                                break;
                            }
                            // No empty cell after merge or shift, stop
                            break;
                        } else if (board[row][col] == board[stepRow + incRow][stepCol + incCol]) {
                            // Merge
                            lastMergedOrShifted = new TileMove(row, col, stepRow + incRow, stepCol + incCol);
                            moves.add(lastMergedOrShifted);
                            break;
                        } else {
                            // Next cell not 0 and not equal to current tile
                            // Move to last merged/shifted cell
                            if (!lastMergedOrShiftedMoved(lastMergedOrShifted)) {
                                lastMergedOrShifted = new TileMove(row, col, stepRow, stepCol);
                                moves.add(lastMergedOrShifted);
                                break;
                            }
                            break;
                        }
                    }
                }
            }

            for (TileMove move : moves) {
                boardChanged |= moveTiles(move);
            }

            if (boardChanged && spawnEnabled) {
                spawnTile();
            }

            return boardChanged;
        }

        private boolean canTileMove(int row, int col) {
            // Check if the current tile can be moved or merged
            for (Direction dir : Direction.values()) {
                int newRow = row + getDelta(dir);
                int newCol = col + getDelta(dir);

                if (!isValidPosition(newRow, newCol)) {
                    continue;
                }

                if (board[row][col] == 0 || board[newRow][newCol] == 0 || board[newRow][newCol] == board[row][col]) {
                    return true;
                }
            }
            return false;
        }

        private int getDelta(Direction dir) {
            if (dir == Direction.UP) {
                return -1;
            } else if (dir == Direction.DOWN) {
                return 1;
            } else if (dir == Direction.LEFT) {
                return -1;
            } else { // Direction.RIGHT
                return 1;
            }
        }

        private boolean isValidPosition(int row, int col) {
            return row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE;
        }

        private boolean isBoardFull() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                for (int col = 0; col < BOARD_SIZE; col++) {
                    if (board[row][col] == 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean lastMergedOrShiftedMoved(TileMove lastMergedOrShifted) {
            if (lastMergedOrShifted == null)
                return false;
            if (lastMergedOrShifted.startRow != lastMergedOrShifted.endRow || lastMergedOrShifted.startCol != lastMergedOrShifted.endCol)
                return true;
            return false;
        }

        private boolean moveTiles(TileMove move) {
            if (move.startRow == move.endRow && move.startCol == move.endCol) {
                return false;
            }

            if (board[move.startRow][move.startCol] == board[move.endRow][move.endCol]) {
                board[move.endRow][move.endCol] *= 2;
                score += board[move.endRow][move.endCol];
                board[move.startRow][move.startCol] = 0;
            } else {
                board[move.endRow][move.endCol] = board[move.startRow][move.startCol];
                board[move.startRow][move.startCol] = 0;
            }

            return true;
        }

        public void reset() {
            Arrays.stream(board).forEach(row -> Arrays.fill(row, 0));
            score = 0;
            spawnEnabled = true;
            rng.setSeed(DEFAULT_SEED);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int row = 0; row < BOARD_SIZE; row++) {
                System.arraycopy(board[row], 0, this.board[row], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            List<int[]> emptyCells = new ArrayList<>();
            for (int row = 0; row < BOARD_SIZE; row++) {
                for (int col = 0; col < BOARD_SIZE; col++) {
                    if (board[row][col] == 0) {
                        emptyCells.add(new int[]{row, col});
                    }
                }
            }

            if (!emptyCells.isEmpty()) {
                int spawnIndex = rng.nextInt(emptyCells.size());
                int spawnValue = rng.nextInt(10) == 0 ? 4 : 2;
                int[] position = emptyCells.get(spawnIndex);
                board[position[0]][position[1]] = spawnValue;
            }
        }

        private class TileMove {
            final int startRow, startCol;
            final int endRow, endCol;

            TileMove(int startRow, int startCol, int endRow, int endCol) {
                this.startRow = startRow;
                this.startCol = startCol;
                this.endRow = endRow;
                this.endCol = endCol;
            }
        }

    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}