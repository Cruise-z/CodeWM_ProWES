
import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Thin entry point that constructs a new Game and returns immediately
        new Game();
    }

    public static class Game {
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.board = new int[4][4];
            this.rng = new Random(123456789L);
            this.score = 0;
            this.spawnEnabled = true;
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        public int[][] getBoard() {
            // Return a defensive deep copy of the board
            int[][] copiedBoard = new int[4][4];
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, copiedBoard[r], 0, 4);
            }
            return copiedBoard;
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
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0 || (r < 3 && board[r][c] == board[r + 1][c])
                            || (c < 3 && board[r][c] == board[r][c + 1])) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            boolean boardChanged = false;
            int[][] tempBoard = new int[4][4];

            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, tempBoard[r], 0, 4);
            }

            switch (dir) {
                case LEFT:
                    boardChanged = moveLeft();
                    break;
                case RIGHT:
                    rotateClockwise(2);
                    boardChanged = moveLeft();
                    rotateClockwise(2);
                    break;
                case UP:
                    rotateClockwise(3);
                    boardChanged = moveLeft();
                    rotateClockwise(1);
                    break;
                case DOWN:
                    rotateClockwise(1);
                    boardChanged = moveLeft();
                    rotateClockwise(3);
                    break;
            }

            if (boardChanged && spawnEnabled) {
                spawn();
            }

            for (int r = 0; r < 4; r++) {
                System.arraycopy(tempBoard[r], 0, board[r], 0, 4);
            }

            return boardChanged;
        }

        private boolean moveLeft() {
            boolean boardChanged = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                int emptyCol = -1;
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] != 0) {
                        if (emptyCol != -1) {
                            board[r][emptyCol] = board[r][c];
                            board[r][c] = 0;
                            boardChanged = true;
                            c--;
                        } else if (lastMergedCol != -1 && lastMergedCol < c - 1 && board[r][lastMergedCol] == board[r][c]) {
                            board[r][lastMergedCol] += board[r][lastMergedCol];
                            board[r][c] = 0;
                            score += board[r][lastMergedCol];
                            lastMergedCol++;
                            boardChanged = true;
                        } else if (lastMergedCol < c - 1 && lastMergedCol < 4 && board[r][lastMergedCol] == board[r][c]) {
                            board[r][lastMergedCol] += board[r][lastMergedCol];
                            board[r][lastMergedCol + 1] = board[r][lastMergedCol];
                            board[r][lastMergedCol] = 0;
                            score += board[r][lastMergedCol];
                            lastMergedCol++;
                            boardChanged = true;
                        } else if (lastMergedCol < c && lastMergedCol < 4 && board[r][lastMergedCol] == board[r][c]) {
                            board[r][lastMergedCol] += board[r][lastMergedCol];
                            board[r][lastMergedCol + 1] = 0;
                            score += board[r][lastMergedCol];
                            lastMergedCol++;
                            boardChanged = true;
                        } else {
                            lastMergedCol++;
                        }
                    } else {
                        if (emptyCol < 0) {
                            emptyCol = c;
                        }
                    }
                }
            }
            return boardChanged;
        }

        private void rotateClockwise(int times) {
            for (int t = 0; t < times; t++) {
                int[][] rotated = new int[4][4];
                for (int r = 0; r < 4; r++) {
                    for (int c = 0; c < 4; c++) {
                        rotated[c][3 - r] = board[r][c];
                    }
                }
                System.arraycopy(rotated, 0, board, 0, 4);
            }
        }

        public void reset() {
            for (int r = 0; r < 4; r++) {
                Arrays.fill(board[r], 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawn() {
            int emptyCellsCount = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyCellsCount++;
                    }
                }
            }
            if (emptyCellsCount > 0) {
                int emptyIndex = rng.nextInt(emptyCellsCount);
                int emptyCellCounter = 0;
                for (int r = 0; r < 4; r++) {
                    for (int c = 0; c < 4; c++) {
                        if (board[r][c] == 0) {
                            if (emptyCellCounter == emptyIndex) {
                                board[r][c] = rng.nextInt(10) == 0 ? 4 : 2;
                                return;
                            }
                            emptyCellCounter++;
                        }
                    }
                }
            }
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}