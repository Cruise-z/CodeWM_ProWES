import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        new Game();
    }

    public static class Game {
        private int[][] board;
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
            int[][] copy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, copy[i], 0, 4);
            }
            return copy;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int row = 0; row < 4; row++) {
                for (int col = 0; col < 4; col++) {
                    if (board[row][col] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (canMove()) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
            boolean moved = false;
            int[][] originalBoard = cloneBoard(board);

            switch (dir) {
                case LEFT:
                    moved = moveLeft();
                    break;
                case RIGHT:
                    moved = moveRight();
                    break;
                case UP:
                    moved = moveUp();
                    break;
                case DOWN:
                    moved = moveDown();
                    break;
            }

            if (moved && spawnEnabled) {
                spawnTile();
            }

            return !Arrays.deepEquals(originalBoard, board);
        }

        private boolean canMove() {
            for (int row = 0; row < 4; row++) {
                for (int col = 0; col < 4; col++) {
                    if (board[row][col] == 0) {
                        return true;
                    }
                    if (row < 3 && board[row][col] == board[row + 1][col]) {
                        return true;
                    }
                    if (col < 3 && board[row][col] == board[row][col + 1]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int row = 0; row < 4; row++) {
                int lastMergedCol = -2;
                for (int col = 0; col < 4; col++) {
                    if (board[row][col] != 0) {
                        int targetCol = findLeftTarget(row, col, lastMergedCol);
                        if (targetCol != col) {
                            board[row][targetCol] += board[row][col];
                            board[row][col] = 0;
                            lastMergedCol = targetCol;
                            moved = true;
                        } else if (targetCol < col - 1) {
                            board[row][targetCol + 1] = board[row][col];
                            board[row][col] = 0;
                            moved = true;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int row = 0; row < 4; row++) {
                int lastMergedCol = 6;
                for (int col = 3; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        int targetCol = findRightTarget(row, col, lastMergedCol);
                        if (targetCol != col) {
                            board[row][targetCol] += board[row][col];
                            board[row][col] = 0;
                            lastMergedCol = targetCol;
                            moved = true;
                        } else if (targetCol > col + 1) {
                            board[row][targetCol - 1] = board[row][col];
                            board[row][col] = 0;
                            moved = true;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int col = 0; col < 4; col++) {
                int lastMergedRow = -2;
                for (int row = 0; row < 4; row++) {
                    if (board[row][col] != 0) {
                        int targetRow = findUpTarget(row, col, lastMergedRow);
                        if (targetRow != row) {
                            board[targetRow][col] += board[row][col];
                            board[row][col] = 0;
                            lastMergedRow = targetRow;
                            moved = true;
                        } else if (targetRow < row - 1) {
                            board[targetRow + 1][col] = board[row][col];
                            board[row][col] = 0;
                            moved = true;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int col = 0; col < 4; col++) {
                int lastMergedRow = 6;
                for (int row = 3; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        int targetRow = findDownTarget(row, col, lastMergedRow);
                        if (targetRow != row) {
                            board[targetRow][col] += board[row][col];
                            board[row][col] = 0;
                            lastMergedRow = targetRow;
                            moved = true;
                        } else if (targetRow > row + 1) {
                            board[targetRow - 1][col] = board[row][col];
                            board[row][col] = 0;
                            moved = true;
                        }
                    }
                }
            }
            return moved;
        }

        private int findLeftTarget(int row, int col, int lastMergedCol) {
            for (int targetCol = 0; targetCol < col; targetCol++) {
                if (board[row][targetCol] == 0) {
                    return targetCol;
                }
                if (board[row][targetCol] == board[row][col] && targetCol != lastMergedCol) {
                    return targetCol;
                }
            }
            return col;
        }

        private int findRightTarget(int row, int col, int lastMergedCol) {
            for (int targetCol = 3; targetCol > col; targetCol--) {
                if (board[row][targetCol] == 0) {
                    return targetCol;
                }
                if (board[row][targetCol] == board[row][col] && targetCol != lastMergedCol) {
                    return targetCol;
                }
            }
            return col;
        }

        private int findUpTarget(int row, int col, int lastMergedRow) {
            for (int targetRow = 0; targetRow < row; targetRow++) {
                if (board[targetRow][col] == 0) {
                    return targetRow;
                }
                if (board[targetRow][col] == board[row][col] && targetRow != lastMergedRow) {
                    return targetRow;
                }
            }
            return row;
        }

        private int findDownTarget(int row, int col, int lastMergedRow) {
            for (int targetRow = 3; targetRow > row; targetRow--) {
                if (board[targetRow][col] == 0) {
                    return targetRow;
                }
                if (board[targetRow][col] == board[row][col] && targetRow != lastMergedRow) {
                    return targetRow;
                }
            }
            return row;
        }

        public void reset() {
            this.board = new int[4][4];
            this.score = 0;
            this.spawnEnabled = true;
            this.rng.setSeed(123456789L);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != 4 || Arrays.stream(board).anyMatch(arr -> arr.length != 4)) {
                throw new IllegalArgumentException("Board must be a 4x4 array.");
            }
            for (int row = 0; row < 4; row++) {
                System.arraycopy(board[row], 0, this.board[row], 0, 4);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            List<int[]> emptyCells = new ArrayList<>();
            for (int row = 0; row < 4; row++) {
                for (int col = 0; col < 4; col++) {
                    if (board[row][col] == 0) {
                        emptyCells.add(new int[]{row, col});
                    }
                }
            }
            if (!emptyCells.isEmpty()) {
                Collections.shuffle(emptyCells, rng);
                int value = rng.nextInt(10) == 0 ? 4 : 2;
                int[] pos = emptyCells.get(0);
                board[pos[0]][pos[1]] = value;
            }
        }

        private int[][] cloneBoard(int[][] board) {
            int[][] copy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, copy[i], 0, 4);
            }
            return copy;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}