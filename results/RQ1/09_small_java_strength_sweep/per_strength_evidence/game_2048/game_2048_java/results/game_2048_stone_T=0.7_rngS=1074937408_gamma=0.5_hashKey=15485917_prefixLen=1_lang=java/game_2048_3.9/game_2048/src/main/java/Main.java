import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        Game game = new Game();
    }

    public static class Game {
        private final int BOARD_SIZE = 4;
        private int[][] board;
        private int score;
        private boolean spawnEnabled;
        private Random rng;

        public Game() {
            this.rng = new Random(123456789L);
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.score = 0;
            this.spawnEnabled = true;
            spawnTwoTiles();
        }

        public int[][] getBoard() {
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
            if (!isFull()) {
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
            boolean moved = false;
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
            if (moved && spawnEnabled) {
                spawnOneTile();
            }
            return moved;
        }

        public void reset() {
            this.rng.setSeed(123456789L);
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.score = 0;
            this.spawnEnabled = true;
            spawnTwoTiles();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTwoTiles() {
            spawnOneTile();
            spawnOneTile();
        }

        private void spawnOneTile() {
            List<int[]> emptyCells = new ArrayList<>();
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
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
            boolean moved = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                List<Integer> tiles = new ArrayList<>();
                for (int r = 0; r < BOARD_SIZE; r++) {
                    if (board[r][c] != 0) {
                        tiles.add(board[r][c]);
                    }
                }
                List<Integer> newTiles = collapseTiles(tiles);
                for (int r = 0; r < BOARD_SIZE; r++) {
                    board[r][c] = (r < newTiles.size()) ? newTiles.get(r) : 0;
                }
                if (!tiles.equals(newTiles)) {
                    moved = true;
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                List<Integer> tiles = new ArrayList<>();
                for (int r = BOARD_SIZE - 1; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        tiles.add(board[r][c]);
                    }
                }
                List<Integer> newTiles = collapseTiles(tiles);
                Collections.reverse(newTiles);
                for (int r = 0; r < BOARD_SIZE; r++) {
                    board[BOARD_SIZE - 1 - r][c] = (r < newTiles.size()) ? newTiles.get(r) : 0;
                }
                if (!tiles.equals(newTiles)) {
                    moved = true;
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                List<Integer> tiles = new ArrayList<>();
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] != 0) {
                        tiles.add(board[r][c]);
                    }
                }
                List<Integer> newTiles = collapseTiles(tiles);
                for (int c = 0; c < BOARD_SIZE; c++) {
                    board[r][c] = (c < newTiles.size()) ? newTiles.get(c) : 0;
                }
                if (!tiles.equals(newTiles)) {
                    moved = true;
                }
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                List<Integer> tiles = new ArrayList<>();
                for (int c = BOARD_SIZE - 1; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        tiles.add(board[r][c]);
                    }
                }
                List<Integer> newTiles = collapseTiles(tiles);
                Collections.reverse(newTiles);
                for (int c = 0; c < BOARD_SIZE; c++) {
                    board[r][BOARD_SIZE - 1 - c] = (c < newTiles.size()) ? newTiles.get(c) : 0;
                }
                if (!tiles.equals(newTiles)) {
                    moved = true;
                }
            }
            return moved;
        }

        private boolean isFull() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean canTileMove(int r, int c) {
            int value = board[r][c];
            if (r > 0 && board[r - 1][c] == value) {
                return true;
            }
            if (r < BOARD_SIZE - 1 && board[r + 1][c] == value) {
                return true;
            }
            if (c > 0 && board[r][c - 1] == value) {
                return true;
            }
            if (c < BOARD_SIZE - 1 && board[r][c + 1] == value) {
                return true;
            }
            return false;
        }

        private List<Integer> collapseTiles(List<Integer> tiles) {
            if (tiles.isEmpty() || tiles.size() == 1) {
                return tiles;
            }
            List<Integer> newTiles = new ArrayList<>();
            Integer previous = null;
            for (Integer current : tiles) {
                if (previous == null) {
                    previous = current;
                } else if (previous.equals(current)) {
                    newTiles.add(previous * 2);
                    this.score += previous * 2;
                    previous = null;
                } else {
                    newTiles.add(previous);
                    previous = current;
                }
            }
            if (previous != null) {
                newTiles.add(previous);
            }
            return newTiles;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}