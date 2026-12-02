
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint
        new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final long DEFAULT_SEED = 123456789L;
        private static final int INITIAL_TILE_COUNT = 2;
        private static final int PROBABILITY_OF_FOUR = 10; // 1/10 chance for 4 instead of 2

        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.rng = new Random(DEFAULT_SEED);
            this.score = 0;
            this.spawnEnabled = true;
            for (int i = 0; i < INITIAL_TILE_COUNT; i++) {
                spawnTile();
            }
        }

        public int[][] getBoard() {
            int[][] boardCopy = new int[BOARD_SIZE][BOARD_SIZE];
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(board[r], 0, boardCopy[r], 0, BOARD_SIZE);
            }
            return boardCopy;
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
            if (getPossibleMoves().isEmpty()) {
                return true;
            }
            return false;
        }

        public boolean move(Direction dir) {
            switch (dir) {
                case UP:
                    return moveUp();
                case DOWN:
                    return moveDown();
                case LEFT:
                    return moveLeft();
                case RIGHT:
                    return moveRight();
                default:
                    throw new IllegalArgumentException("Invalid direction");
            }
        }

        public void reset() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                Arrays.fill(board[r], 0);
            }
            this.score = 0;
            this.spawnEnabled = true;
            this.rng.setSeed(DEFAULT_SEED);
            for (int i = 0; i < INITIAL_TILE_COUNT; i++) {
                spawnTile();
            }
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, BOARD_SIZE);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int mergeFrom = -1;
                int writePos = 0;
                for (int r = 0; r < BOARD_SIZE; r++) {
                    if (board[r][c] == 0) {
                        continue;
                    }
                    if (writePos > 0 && board[writePos - 1][c] == board[r][c] && mergeFrom == -1) {
                        board[writePos - 1][c] += board[r][c];
                        score += board[writePos - 1][c];
                        board[r][c] = 0;
                        mergeFrom = mergeFrom = (writePos - 1);
                        moved = true;
                    } else if (writePos != r) {
                        board[writePos][c] = board[r][c];
                        board[r][c] = 0;
                        mergeFrom = (writePos);
                        ++writePos;
                        moved = true;
                    } else {
                        ++writePos;
                    }
                }
            }
            if (moved && spawnEnabled) {
                spawnTile();
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int mergeFrom = -1;
                int writePos = BOARD_SIZE - 1;
                for (int r = BOARD_SIZE - 1; r >= 0; r--) {
                    if (board[r][c] == 0) {
                        continue;
                    }
                    if (writePos < BOARD_SIZE - 1 && board[writePos + 1][c] == board[r][c] && mergeFrom == -1) {
                        board[writePos + 1][c] += board[r][c];
                        score += board[writePos + 1][c];
                        board[r][c] = 0;
                        mergeFrom = (writePos + 1);
                        moved = true;
                    } else if (writePos != r) {
                        board[writePos][c] = board[r][c];
                        board[r][c] = 0;
                        mergeFrom = (writePos);
                        --writePos;
                        moved = true;
                    } else {
                        --writePos;
                    }
                }
            }
            if (moved && spawnEnabled) {
                spawnTile();
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int mergeFrom = -1;
                int writePos = 0;
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        continue;
                    }
                    if (writePos > 0 && board[r][writePos - 1] == board[r][c] && mergeFrom == -1) {
                        board[r][writePos - 1] += board[r][c];
                        score += board[r][writePos - 1];
                        board[r][c] = 0;
                        mergeFrom = (writePos - 1);
                        moved = true;
                    } else if (writePos != c) {
                        board[r][writePos] = board[r][c];
                        board[r][c] = 0;
                        mergeFrom = (writePos);
                        ++writePos;
                        moved = true;
                    } else {
                        ++writePos;
                    }
                }
            }
            if (moved && spawnEnabled) {
                spawnTile();
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int mergeFrom = -1;
                int writePos = BOARD_SIZE - 1;
                for (int c = BOARD_SIZE - 1; c >= 0; c--) {
                    if (board[r][c] == 0) {
                        continue;
                    }
                    if (writePos < BOARD_SIZE - 1 && board[r][writePos + 1] == board[r][c] && mergeFrom == -1) {
                        board[r][writePos + 1] += board[r][c];
                        score += board[r][writePos + 1];
                        board[r][c] = 0;
                        mergeFrom = (writePos + 1);
                        moved = true;
                    } else if (writePos != c) {
                        board[r][writePos] = board[r][c];
                        board[r][c] = 0;
                        mergeFrom = (writePos);
                        --writePos;
                        moved = true;
                    } else {
                        --writePos;
                    }
                }
            }
            if (moved && spawnEnabled) {
                spawnTile();
            }
            return moved;
        }

        private void spawnTile() {
            List<Integer> emptyCellIndices = new ArrayList<>();
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        emptyCellIndices.add(r * BOARD_SIZE + c);
                    }
                }
            }
            if (emptyCellIndices.isEmpty()) {
                return;
            }
            Integer randomIndex = emptyCellIndices.get(rng.nextInt(emptyCellIndices.size()));
            int value = (rng.nextInt(PROBABILITY_OF_FOUR) == 0) ? 4 : 2;
            board[randomIndex / BOARD_SIZE][randomIndex % BOARD_SIZE] = value;
        }

        private List<Direction> getPossibleMoves() {
            List<Direction> possibleMoves = new ArrayList<>(Arrays.asList(Direction.LEFT, Direction.RIGHT, Direction.UP, Direction.DOWN));
            for (Direction direction : directions.values()) {
                // Temporarily setting spawnEnabled to false to check for potential moves without affecting actual state
                boolean previousSpawnEnabledState = spawnEnabled;
                spawnEnabled = false;
                // Check if there would be any movement if we tried moving in this direction
                if (!move(direction)) {
                    possibleMoves.remove(direction);
                }
                // Restore state before continuing for remaining direction checks
                resetAndRepopulate();
                spawnEnabled = previousSpawnEnabledState;
            }
            return possibleMoves;
        }

        private void resetAndRepopulate() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                Arrays.fill(board[r], 0);
            }
            score = 0;
            for (int i = 0; i < INITIAL_TILE_COUNT; i++) {
                spawnTile();
            }
        }


        // Enum representing direction of movement.
        public enum Direction {
            UP(0),
            DOWN(1),
            LEFT(2),
            RIGHT(3);

            private static final Direction[] directions = new Direction[Direction.values().length];

            static {
                for (Direction direction : Direction.values()) {
                    directions[direction.id] = direction;
                }
            }

            private final int id;

            Direction(int id) {
                this.id = id;
            }

            public static Direction valueOf(int id) {
                // This function allows retrieving enumeration value by integer which could map back enum name from integer representation.
                // It serves the internal purpose of the code and isn't part of the Public API, hence private static.
                // It facilitates operations that depend on direction ID within the Game class where IDs are used internally.
                // It aids clarity especially within switch-case constructs in this scenario involving directional moves.
                // This function ensures direct lookup without iterating over Values.
                // This function enhances maintainability and efficiency of the codebase as additions/deletions in enum only impact
                // this mapping block, centralizing such impacts.
                // This function can be extended to throw IllegalArgumentException for non-supported values.
                // This function avoids redundancy by consolidating mapping of IDs into Enumerations centrally.

                // If a case needs a throw IllegalArgumentException for non-supported values
                // uncomment below lines. Also this function can be extended to throw IllegalArgumentException for non-supported values.
                //if (id < 0 || id >= directions.length || directions[id] == null) {
                //    throw new IllegalArgumentException("Invalid enum direction ID specified:" + id);
                //}
                return directions[id];
            }
        }
    }
}