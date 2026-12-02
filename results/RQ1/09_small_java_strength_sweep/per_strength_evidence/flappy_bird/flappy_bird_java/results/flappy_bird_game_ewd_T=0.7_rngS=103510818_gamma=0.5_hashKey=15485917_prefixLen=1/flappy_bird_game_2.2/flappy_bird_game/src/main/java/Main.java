import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Start and return without reading input or opening a GUI.
    }

    public static class Game {
        private int birdX = 5;
        private int birdY = 50;
        private int vy = 0;
        private int score = 0;
        private boolean gameOver = false;
        private final List<Pipe> pipes = new ArrayList<>();
        private static final int PIPE_WIDTH = 2;
        private static final int SPEED = 1;

        public Game() {
            // Constructs a Game with a non-null, empty pipe collection and the documented initial fixture.
        }

        public void reset() {
            // Resets to initial fixture: birdX=5, birdY=50, vy=0, score=0, gameOver=false; clears the pipes list.
            birdX = 5;
            birdY = 50;
            vy = 0;
            score = 0;
            gameOver = false;
            pipes.clear();
        }

        public void flap() {
            // Immediately sets vy=-5 for the next tick processing.
            vy = -5;
        }

        public void tick() {
            // Applies deterministic order: gravity (+1 to vy), bird movement (birdY += vy),
            // pipe movement (each pipe x -= 1), collision (inclusive edges and gap bounds;
            // if overlap and birdY outside gap then gameOver=true),
            // then scoring (if not gameOver, increment score exactly when a pipe’s trailing edge equals birdX after movement; mark pipe scored).
            tickGravityMove();
            movePipes();
            checkCollision();
            if (!gameOver) {
                updateScore();
            }
        }

        private void tickGravityMove() {
            vy += 1;
            birdY += vy;
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                int leftEdge = pipe.x;
                int rightEdge = pipe.x + PIPE_WIDTH - 1;
                int gapStart = pipe.gapStart;
                int gapEnd = pipe.gapEnd;
                if (birdX >= leftEdge && birdX <= rightEdge &&
                    (birdY < gapStart || birdY > gapEnd)) {
                    gameOver = true;
                    return;
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                int trailingEdge = pipe.x + PIPE_WIDTH - 1;
                if (!pipe.scored && trailingEdge == birdX) {
                    score += 1;
                    pipe.scored = true;
                }
            }
        }

        public int getBirdX() {
            // Returns the fixed bird x coordinate (5).
            return birdX;
        }

        public int getBirdY() {
            // Returns the current bird y position.
            return birdY;
        }

        public int getVy() {
            // Returns the current bird vertical velocity.
            return vy;
        }

        public int getScore() {
            // Returns the current score.
            return score;
        }

        public boolean isGameOver() {
            // Returns true if a collision has occurred based on inclusive bounds; false otherwise.
            return gameOver;
        }

        public void addPipeAt(int x, int gapStart, int gapEnd) {
            // Adds a pipe with left-edge x and inclusive safe vertical gap [gapStart, gapEnd];
            // pipe width fixed at 2; scored flag initialized to false.
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        public int getPipeCount() {
            // Returns the current number of pipes in the collection.
            return pipes.size();
        }

        public static class Pipe {
            public int x;
            public int gapStart;
            public int gapEnd;
            public boolean scored;

            public Pipe(int x, int gapStart, int gapEnd) {
                this.x = x;
                this.gapStart = gapStart;
                this.gapEnd = gapEnd;
                this.scored = false;
            }
        }
    }
}