import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately.
        new Game();
    }

    public static class Game {
        private final int[][] board;
        private final Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.board = new int[4][4];
            this.rng = new Random(123456789L);
            this.score = 0;
            this.spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board.
            int[][] boardCopy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                boardCopy[i] = Arrays.copyOf(board[i], 4);
            }
            return boardCopy;
        }

        public int getScore() {
            // Returns the cumulative score.
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048.
            for (int[] row : board) {
                for (int tile : row) {
                    if (tile >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            // Returns true when no moves are possible.
            if (canMove()) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules.
            boolean boardChanged = false;
            int[][] newBoard = new int[4][4];

            switch (dir) {
                case UP:
                    boardChanged = moveUp(newBoard);
                    break;
                case DOWN:
                    boardChanged = moveDown(newBoard);
                    break;
                case LEFT:
                    boardChanged = moveLeft(newBoard);
                    break;
                case RIGHT:
                    boardChanged = moveRight(newBoard);
                    break;
            }

            if (boardChanged) {
                board = newBoard;
                score += calculateScore(newBoard);
                if (spawnEnabled) {
                    spawnTile();
                }
            }

            return boardChanged;
        }

        public void reset() {
            // Resets to initial deterministic state.
            for (int i = 0; i < 4; i++) {
                Arrays.fill(board[i], 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array.
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Spawns a tile with value 2 or 4 in an empty cell.
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int emptyCount = 0;
            for (int[] row : board) {
                for (int tile : row) {
                    if (tile == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCount);
            int currentEmpty = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (currentEmpty == spawnIndex) {
                            board[r][c] = value;
                            return;
                        }
                        currentEmpty++;
                    }
                }
            }
        }

        private boolean canMove() {
            // Checks if any move is possible.
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        return true;
                    }
                    if (r < 3 && board[r][c] == board[r + 1][c]) {
                        return true;
                    }
                    if (c < 3 && board[r][c] == board[r][c + 1]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean moveUp(int[][] newBoard) {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                int newRow = 0;
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] != 0) {
                        if (newRow > 0 && newBoard[newRow - 1][c] == board[r][c] && lastMergedRow != newRow - 1) {
                            newBoard[newRow - 1][c] *= 2;
                            lastMergedRow = newRow - 1;
                        } else {
                            newBoard[newRow][c] = board[r][c];
                            newRow++;
                        }
                        changed |= (newRow != r + 1 || lastMergedRow == newRow - 1);
                    }
                }
                while (newRow < 4) {
                    newBoard[newRow][c] = 0;
                    newRow++;
                }
            }
            return changed;
        }

        private boolean moveDown(int[][] newBoard) {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                int newRow = 3;
                for (int r = 3; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        if (newRow < 3 && newBoard[newRow + 1][c] == board[r][c] && lastMergedRow != newRow + 1) {
                            newBoard[newRow + 1][c] *= 2;
                            lastMergedRow = newRow + 1;
                        } else {
                            newBoard[newRow][c] = board[r][c];
                            newRow--;
                        }
                        changed |= (newRow != r - 1 || lastMergedRow == newRow + 1);
                    }
                }
                while (newRow >= 0) {
                    newBoard[newRow][c] = 0;
                    newRow--;
                }
            }
            return changed;
        }

        private boolean moveLeft(int[][] newBoard) {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                int newCol = 0;
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] != 0) {
                        if (newCol > 0 && newBoard[r][newCol - 1] == board[r][c] && lastMergedCol != newCol - 1) {
                            newBoard[r][newCol - 1] *= 2;
                            lastMergedCol = newCol - 1;
                        } else {
                            newBoard[r][newCol] = board[r][c];
                            newCol++;
                        }
                        changed |= (newCol != c + 1 || lastMergedCol == newCol - 1);
                    }
                }
                while (newCol < 4) {
                    newBoard[r][newCol] = 0;
                    newCol++;
                }
            }
            return changed;
        }

        private boolean moveRight(int[][] newBoard) {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                int newCol = 3;
                for (int c = 3; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        if (newCol < 3 && newBoard[r][newCol + 1] == board[r][c] && lastMergedCol != newCol + 1) {
                            newBoard[r][newCol + 1] *= 2;
                            lastMergedCol = newCol + 1;
                        } else {
                            newBoard[r][newCol] = board[r][c];
                            newCol--;
                        }
                        changed |= (newCol != c - 1 || lastMergedCol == newCol + 1);
                    }
                }
                while (newCol >= 0) {
                    newBoard[r][newCol] = 0;
                    newCol--;
                }
            }
            return changed;
        }

        private int calculateScore(int[][] newBoard) {
            int newScore = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (newBoard[r][c] != board[r][c]) {
                        newScore += Math.abs(newBoard[r][c] - board[r][c]);
                    }
                }
            }
            return newScore;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}