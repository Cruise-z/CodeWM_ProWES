import java.util.ArrayList;
import java.util.Collections;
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
            spawnTwoTiles();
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
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell >= 2048) {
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
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (canMergeWithNeighbor(i, j)) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            boolean hasMoved = false;
            switch (dir) {
                case UP:
                    hasMoved = moveUp();
                    break;
                case DOWN:
                    hasMoved = moveDown();
                    break;
                case LEFT:
                    hasMoved = moveLeft();
                    break;
                case RIGHT:
                    hasMoved = moveRight();
                    break;
                default:
                    throw new IllegalArgumentException("Unknown direction");
            }
            if (hasMoved && spawnEnabled) {
                spawnOneTile();
            }
            return hasMoved;
        }

        public void reset() {
            board = new int[4][4];
            rng.setSeed(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTwoTiles();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != 4 || board[0].length != 4) {
                throw new IllegalArgumentException("Board must be 4x4");
            }
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTwoTiles() {
            spawnOneTile();
            spawnOneTile();
        }

        private void spawnOneTile() {
            List<int[]> emptyPositions = getEmptyPositions();
            if (!emptyPositions.isEmpty()) {
                int[] position = emptyPositions.get(rng.nextInt(emptyPositions.size()));
                int value = (rng.nextInt(10) == 0) ? 4 : 2;
                board[position[0]][position[1]] = value;
            }
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                List<Integer> column = getColumn(c);
                List<Integer> mergedColumn = mergeList(column);
                moved |= !column.equals(mergedColumn);
                setColumn(c, mergedColumn);
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                List<Integer> column = getColumn(c);
                Collections.reverse(column);
                List<Integer> mergedColumn = mergeList(column);
                Collections.reverse(mergedColumn);
                moved |= !column.equals(mergedColumn);
                setColumn(c, mergedColumn);
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                List<Integer> row = getRow(r);
                List<Integer> mergedRow = mergeList(row);
                moved |= !row.equals(mergedRow);
                setRow(r, mergedRow);
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                List<Integer> row = getRow(r);
                Collections.reverse(row);
                List<Integer> mergedRow = mergeList(row);
                Collections.reverse(mergedRow);
                moved |= !row.equals(mergedRow);
                setRow(r, mergedRow);
            }
            return moved;
        }

        private List<Integer> mergeList(List<Integer> tiles) {
            List<Integer> nonZeroTiles = removeZeros(tiles);
            List<Integer> mergedTiles = new ArrayList<>();
            boolean hasMergedLast = false;
            for (int i = 0; i < nonZeroTiles.size(); i++) {
                int value = nonZeroTiles.get(i);
                if (!hasMergedLast && i + 1 < nonZeroTiles.size() && nonZeroTiles.get(i).equals(nonZeroTiles.get(i + 1))) {
                    value += nonZeroTiles.get(i);
                    i++;
                    hasMergedLast = true;
                    score += value;
                } else {
                    hasMergedLast = false;
                }
                mergedTiles.add(value);
            }
            padWithZeros(mergedTiles, 4);
            return mergedTiles;
        }

        private boolean isFull() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean canMergeWithNeighbor(int r, int c) {
            if (c < 3 && board[r][c] == board[r][c + 1]) {
                return true;
            }
            if (r < 3 && board[r][c] == board[r + 1][c]) {
                return true;
            }
            if (c > 0 && board[r][c] == board[r][c - 1]) {
                return true;
            }
            if (r > 0 && board[r][c] == board[r - 1][c]) {
                return true;
            }
            return false;
        }

        private List<int[]> getEmptyPositions() {
            List<int[]> positions = new ArrayList<>();
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        positions.add(new int[]{r, c});
                    }
                }
            }
            return positions;
        }

        private List<Integer> removeZeros(List<Integer> tiles) {
            List<Integer> nonZeroTiles = new ArrayList<>();
            for (Integer tile : tiles) {
                if (tile != 0) {
                    nonZeroTiles.add(tile);
                }
            }
            return nonZeroTiles;
        }

        private void padWithZeros(List<Integer> tiles, int size) {
            while (tiles.size() < size) {
                tiles.add(0);
            }
        }

        private List<Integer> getColumn(int col) {
            List<Integer> column = new ArrayList<>();
            for (int r = 0; r < 4; r++) {
                column.add(board[r][col]);
            }
            return column;
        }

        private void setColumn(int col, List<Integer> column) {
            for (int r = 0; r < 4; r++) {
                board[r][col] = column.get(r);
            }
        }

        private List<Integer> getRow(int row) {
            List<Integer> rowData = new ArrayList<>();
            Collections.addAll(rowData, board[row]);
            return rowData;
        }

        private void setRow(int row, List<Integer> rowData) {
            Collections.copy(getRowList(row), rowData);
        }

        private List<Integer> getRowList(int row) {
            List<Integer> rowData = new ArrayList<>();
            Collections.addAll(rowData, board[row]);
            return rowData;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}