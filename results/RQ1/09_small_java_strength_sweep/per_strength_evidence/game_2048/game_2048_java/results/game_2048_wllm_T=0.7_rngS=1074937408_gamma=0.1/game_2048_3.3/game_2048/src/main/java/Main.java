
import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Construct a new Game with default deterministic seed and return immediately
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
            // Return a defensive deep copy of the 4x4 board
            int[][] copiedBoard = new int[4][4];
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, copiedBoard[r], 0, 4);
            }
            return copiedBoard;
        }

        public int getScore() {
            return this.score;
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
            int[][] newBoard = new int[4][4];

            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, newBoard[r], 0, 4);
            }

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
                this.board = newBoard;
                if (spawnEnabled) {
                    spawn();
                }
            }

            return boardChanged;
        }

        private boolean moveUp(int[][] newBoard) {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int lastEmptyRow = 0;
                int mergeValue = -1;
                for (int r = 0; r < 4; r++) {
                    if (newBoard[r][c] != 0) {
                        if (newBoard[r][c] == mergeValue) {
                            newBoard[lastEmptyRow - 1][c] *= 2;
                            score += newBoard[lastEmptyRow - 1][c];
                            newBoard[r][c] = 0;
                            mergeValue = -1;
                            changed = true;
                        } else {
                            if (r != lastEmptyRow) {
                                newBoard[lastEmptyRow][c] = newBoard[r][c];
                                newBoard[r][c] = 0;
                                changed = true;
                            }
                            mergeValue = newBoard[lastEmptyRow][c];
                            lastEmptyRow++;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown(int[][] newBoard) {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int lastEmptyRow = 3;
                int mergeValue = -1;
                for (int r = 3; r >= 0; r--) {
                    if (newBoard[r][c] != 0) {
                        if (newBoard[r][c] == mergeValue) {
                            newBoard[lastEmptyRow + 1][c] *= 2;
                            score += newBoard[lastEmptyRow + 1][c];
                            newBoard[r][c] = 0;
                            mergeValue = -1;
                            changed = true;
                        } else {
                            if (r != lastEmptyRow) {
                                newBoard[lastEmptyRow][c] = newBoard[r][c];
                                newBoard[r][c] = 0;
                                changed = true;
                            }
                            mergeValue = newBoard[lastEmptyRow][c];
                            lastEmptyRow--;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft(int[][] newBoard) {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int lastEmptyCol = 0;
                int mergeValue = -1;
                for (int c = 0; c < 4; c++) {
                    if (newBoard[r][c] != 0) {
                        if (newBoard[r][c] == mergeValue) {
                            newBoard[r][lastEmptyCol - 1] *= 2;
                            score += newBoard[r][lastEmptyCol - 1];
                            newBoard[r][c] = 0;
                            mergeValue = -1;
                            changed = true;
                        } else {
                            if (c != lastEmptyCol) {
                                newBoard[r][lastEmptyCol] = newBoard[r][c];
                                newBoard[r][c] = 0;
                                changed = true;
                            }
                            mergeValue = newBoard[r][lastEmptyCol];
                            lastEmptyCol++;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight(int[][] newBoard) {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int lastEmptyCol = 3;
                int mergeValue = -1;
                for (int c = 3; c >= 0; c--) {
                    if (newBoard[r][c] != 0) {
                        if (newBoard[r][c] == mergeValue) {
                            newBoard[r][lastEmptyCol + 1] *= 2;
                            score += newBoard[r][lastEmptyCol + 1];
                            newBoard[r][c] = 0;
                            mergeValue = -1;
                            changed = true;
                        } else {
                            if (c != lastEmptyCol) {
                                newBoard[r][lastEmptyCol] = newBoard[r][c];
                                newBoard[r][c] = 0;
                                changed = true;
                            }
                            mergeValue = newBoard[r][lastEmptyCol];
                            lastEmptyCol--;
                        }
                    }
                }
            }
            return changed;
        }

        public void reset() {
            this.board = new int[4][4];
            this.score = 0;
            this.spawnEnabled = true;
            this.rng.setSeed(123456789L);
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, 4);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawn() {
            int emptyCount = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (this.board[r][c] == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount > 0) {
                int index = rng.nextInt(emptyCount);
                int emptyIndex = 0;
                for (int r = 0; r < 4; r++) {
                    for (int c = 0; c < 4; c++) {
                        if (this.board[r][c] == 0) {
                            if (emptyIndex == index) {
                                this.board[r][c] = (rng.nextInt(10) == 0) ? 4 : 2;
                                return;
                            }
                            emptyIndex++;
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