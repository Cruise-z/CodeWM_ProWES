
import java.util.ArrayList;
import java.util.List;

public class Main {

    /**
     * Starts and returns without reading input or opening a GUI.
     */
    public static void main(String[] args) {
        Game game = new Game();
        // Simple demo: add a pipe and tick
        game.addPipeAt(6, 0, 10);
        game.tick();
        game.flap();
        game.tick();
        game.tick();
        System.out.println("Game Over: " + game.isGameOver());
        System.out.println("Score: " + game.getScore());
    }

    /**
     * Game class representing the state and behavior of the Flappy Bird game.
     */
    public static class Game {
        private final List<Pipe> pipes = new ArrayList<>();
        private final int BIRD_X = 5;
        private final int PIPE_WIDTH = 2;
        private final int SPEED = 1;

        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;

        /**
         * Constructs a Game with a non-null, empty pipe collection and the documented initial fixture.
         */
        public Game() {
            reset();
        }

        /**
         * Resets to initial fixture: birdX=5, birdY=50, vy=0, score=0, gameOver=false; clears the pipes list.
         */
        public void reset() {
            birdY = 50;
            vy = 0;
            score = 0;
            gameOver = false;
            pipes.clear();
        }

        /**
         * Immediately sets vy=-5 for the next tick processing.
         */
        public void flap() {
            vy = -5;
        }

        /**
         * Applies deterministic order: gravity (+1 to vy), bird movement (birdY += vy), pipe movement (each pipe x -= 1),
         * collision (inclusive edges and gap bounds; if overlap and birdY outside gap then gameOver=true), then scoring
         * (if not gameOver, increment score exactly when a pipe's trailing edge equals birdX after movement; mark pipe scored).
         */
        public void tick() {
            if (gameOver) return;

            tickGravityMove();
            moveBird();
            movePipes();
            checkCollision();
            if (!gameOver) {
                updateScore();
            }
        }

        private void tickGravityMove() {
            vy++;
        }

        private void moveBird() {
            birdY += vy;
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
            // Remove pipes that are completely off-screen to prevent infinite growth of the list
            pipes.removeIf(pipe -> pipe.x < -PIPE_WIDTH);
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                int pipeXLeft = pipe.x;
                int pipeXRight = pipeXLeft + PIPE_WIDTH - 1;

                if (BIRD_X >= pipeXLeft && BIRD_X <= pipeXRight && (birdY < pipe.gapStart || birdY > pipe.gapEnd)) {
                    gameOver = true;
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                int pipeXLeft = pipe.x;
                int pipeXRight = pipeXLeft + PIPE_WIDTH - 1;

                if (BIRD_X == pipeXRight && !pipe.scored) {
                    score++;
                    pipe.scored = true;
                }
            }
        }

        /**
         * Returns the fixed bird x coordinate (5).
         */
        public int getBirdX() {
            return BIRD_X;
        }

        /**
         * Returns the current bird y position.
         */
        public int getBirdY() {
            return birdY;
        }

        /**
         * Returns the current bird vertical velocity.
         */
        public int getVy() {
            return vy;
        }

        /**
         * Returns the current score.
         */
        public int getScore() {
            return score;
        }

        /**
         * Returns true if a collision has occurred based on inclusive bounds; false otherwise.
         */
        public boolean isGameOver() {
            return gameOver;
        }

        /**
         * Adds a pipe with left-edge x and inclusive safe vertical gap [gapStart, gapEnd];
         * pipe width fixed at 2; scored flag initialized to false.
         */
        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        /**
         * Returns the current number of pipes in the collection.
         */
        public int getPipeCount() {
            return pipes.size();
        }

        /**
         * Pipe class representing a pipe obstacle in the Flappy Bird game.
         */
        public static class Pipe {
            public final int x;
            public final int gapStart;
            public final int gapEnd;
            public boolean scored;

            /**
             * Constructs a Pipe with the specified properties.
             */
            public Pipe(int x, int gapStart, int gapEnd) {
                this.x = x;
                this.gapStart = gapStart;
                this.gapEnd = gapEnd;
                this.scored = false;
            }
        }
    }
}