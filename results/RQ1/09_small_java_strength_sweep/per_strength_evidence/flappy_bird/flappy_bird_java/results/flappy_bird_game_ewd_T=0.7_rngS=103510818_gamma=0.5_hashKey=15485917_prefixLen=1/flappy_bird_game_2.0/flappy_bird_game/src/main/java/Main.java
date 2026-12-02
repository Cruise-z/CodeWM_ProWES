import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Start and return without reading input or opening a GUI.
        Game game = new Game();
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
            reset();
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
            // pipe movement (each pipe x -= 1), collision, then scoring.
            tickGravityMove();
            movePipes();
            checkCollision();
            if (!gameOver) {
                updateScore();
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
            // Adds a pipe with left-edge x and inclusive safe vertical gap [gapStart, gapEnd].
            // pipe width fixed at 2; scored flag initialized to false.
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        public int getPipeCount() {
            // Returns the current number of pipes in the collection.
            return pipes.size();
        }

        private void tickGravityMove() {
            // Apply gravity
            vy++;
            // Move the bird
            birdY += vy;
        }

        private void movePipes() {
            // Move pipes to the left
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        private void checkCollision() {
            // Check for collision with pipes
            for (Pipe pipe : pipes) {
                if (birdX >= pipe.x && birdX <= pipe.x + PIPE_WIDTH &&
                    (birdY < pipe.gapStart || birdY > pipe.gapEnd)) {
                    gameOver = true;
                    return;
                }
            }
        }

        private void updateScore() {
            // Update score if a pipe's trailing edge equals birdX
            for (Pipe pipe : pipes) {
                if (birdX == pipe.x + PIPE_WIDTH && !pipe.scored) {
                    score++;
                    pipe.scored = true;
                }
            }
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