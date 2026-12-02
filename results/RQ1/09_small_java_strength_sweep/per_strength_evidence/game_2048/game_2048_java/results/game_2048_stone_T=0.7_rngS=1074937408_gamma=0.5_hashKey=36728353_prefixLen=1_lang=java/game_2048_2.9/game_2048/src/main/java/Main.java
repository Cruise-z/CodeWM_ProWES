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
        private Random rng;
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
            int[][] boardCopy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                boardCopy[i] = Arrays.copyOf(this.board[i], 4);
            }
            return boardCopy;
        }

        public int getScore() {
            return this.score;
        }

        public boolean isWon() {
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (this.board[i][j] >= 2048) {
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
            int[][] originalBoard = cloneBoard(this.board);

            switch (dir) {
                case UP:
                    moved = moveUp();
                    break;
                case DOWN:
                    moved = moveDown();
                    break;
                case LEFT:
                    moved = moveLeft();
                    break;
                case RIGHT:
                    moved = moveRight();
                    break;
            }

            if (moved && this.spawnEnabled) {
                spawnTile();
            }

            return !Arrays.deepEquals(originalBoard, this.board);
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int col = 0; col < 4; col++) {
                List<Integer> nonZeroTiles = new ArrayList<>();
                for (int row = 0; row < 4; row++) {
                    if (this.board[row][col] != 0) {
                        nonZeroTiles.add(this.board[row][col]);
                    }
                }

                for (int row = 0; row < 4; row++) {
                    if (!nonZeroTiles.isEmpty()) {
                        int tileValue = nonZeroTiles.remove(0);
                        if (!moved && row > 0 && this.board[row - 1][col] == tileValue) {
                            this.board[row - 1][col] *= 2;
                            this.score += this.board[row - 1][col];
                            moved = true;
                        } else {
                            this.board[row][col] = tileValue;
                        }
                    } else {
                        this.board[row][col] = 0;
                    }
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int col = 0; col < 4; col++) {
                List<Integer> nonZeroTiles = new ArrayList<>();
                for (int row = 3; row >= 0; row--) {
                    if (this.board[row][col] != 0) {
                        nonZeroTiles.add(this.board[row][col]);
                    }
                }

                for (int row = 3; row >= 0; row--) {
                    if (!nonZeroTiles.isEmpty()) {
                        int tileValue = nonZeroTiles.remove(0);
                        if (!moved && row < 3 && this.board[row + 1][col] == tileValue) {
                            this.board[row + 1][col] *= 2;
                            this.score += this.board[row + 1][col];
                            moved = true;
                        } else {
                            this.board[row][col] = tileValue;
                        }
                    } else {
                        this.board[row][col] = 0;
                    }
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int row = 0; row < 4; row++) {
                List<Integer> nonZeroTiles = new ArrayList<>();
                for (int col = 0; col < 4; col++) {
                    if (this.board[row][col] != 0) {
                        nonZeroTiles.add(this.board[row][col]);
                    }
                }

                for (int col = 0; col < 4; col++) {
                    if (!nonZeroTiles.isEmpty()) {
                        int tileValue = nonZeroTiles.remove(0);
                        if (!moved && col > 0 && this.board[row][col - 1] == tileValue) {
                            this.board[row][col - 1] *= 2;
                            this.score += this.board[row][col - 1];
                            moved = true;
                        } else {
                            this.board[row][col] = tileValue;
                        }
                    } else {
                        this.board[row][col] = 0;
                    }
                }
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int row = 0; row < 4; row++) {
                List<Integer> nonZeroTiles = new ArrayList<>();
                for (int col = 3; col >= 0; col--) {
                    if (this.board[row][col] != 0) {
                        nonZeroTiles.add(this.board[row][col]);
                    }
                }

                for (int col = 3; col >= 0; col--) {
                    if (!nonZeroTiles.isEmpty()) {
                        int tileValue = nonZeroTiles.remove(0);
                        if (!moved && col < 3 && this.board[row][col + 1] == tileValue) {
                            this.board[row][col + 1] *= 2;
                            this.score += this.board[row][col + 1];
                            moved = true;
                        } else {
                            this.board[row][col] = tileValue;
                        }
                    } else {
                        this.board[row][col] = 0;
                    }
                }
            }
            return moved;
        }

        private boolean canMove() {
            for (int row = 0; row < 4; row++) {
                for (int col = 0; col < 4; col++) {
                    if (this.board[row][col] == 0) {
                        return true;
                    }
                    if (row < 3 && this.board[row][col] == this.board[row + 1][col]) {
                        return true;
                    }
                    if (col < 3 && this.board[row][col] == this.board[row][col + 1]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private void reset() {
            this.board = new int[4][4];
            this.score = 0;
            this.spawnEnabled = true;
            this.rng.setSeed(123456789L);
            spawnTile();
            spawnTile();
        }

        private void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            List<int[]> emptyCells = new ArrayList<>();
            for (int row = 0; row < 4; row++) {
                for (int col = 0; col < 4; col++) {
                    if (this.board[row][col] == 0) {
                        emptyCells.add(new int[]{row, col});
                    }
                }
            }

            if (!emptyCells.isEmpty()) {
                int index = this.rng.nextInt(emptyCells.size());
                int value = (this.rng.nextInt(10) == 0) ? 4 : 2;
                int[] position = emptyCells.get(index);
                this.board[position[0]][position[1]] = value;
            }
        }

        private int[][] cloneBoard(int[][] original) {
            int[][] copy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(original[i], 0, copy[i], 0, 4);
            }
            return copy;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}