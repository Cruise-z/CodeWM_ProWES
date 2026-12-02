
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
        System.out.println("Game Score: " + game.getScore()); // For demonstration purposes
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
         * collision, then scoring if not gameOver.
         */
        public void tick() {
            if (gameOver) {
                return;
            }
            tickGravityMove();
            movePipes();
            checkCollision();
            if (!gameOver) {
                updateScore();
            }
        }

        private void tickGravityMove() {
            vy++;
            birdY += vy;
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
            // Remove pipes that are offscreen
            pipes.removeIf(pipe -> pipe.x < -PIPE_WIDTH);
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                int x = pipe.x;
                int gapStart = pipe.gapStart;
                int gapEnd = pipe.gapEnd;
                int birdX = getBirdX();
                int birdY = getBirdY();

                // Inclusive collision check
                if ((birdX >= x && birdX <= x + PIPE_WIDTH - 1 || x <= birdX && birdX <= x + PIPE_WIDTH - 1)
                        && (birdY < gapStart || birdY > gapEnd)) {
                    gameOver = true;
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                int x = pipe.x;
                int birdX = getBirdX();
                if (x + PIPE_WIDTH - 1 == birdX && !pipe.scored) {
                    score++;
                    pipe.scored = true;
                }
            }
        }

        /**
         * Returns the fixed bird x coordinate (5).
         * @return the x-coordinate of the bird
         */
        public int getBirdX() {
            return BIRD_X;
        }

        /**
         * Returns the current bird y position.
         * @return the y-coordinate of the bird
         */
        public int getBirdY() {
            return birdY;
        }

        /**
         * Returns the current bird vertical velocity.
         * @return the bird vertical velocity
         */
        public int getVy() {
            return vy;
        }

        /**
         * Returns the current score.
         * @return the current score
         */
        public int getScore() {
            return score;
        }

        /**
         * Returns true if a collision has occurred based on inclusive bounds; false otherwise.
         * @return true if game is over, false otherwise
         */
        public boolean isGameOver() {
            return gameOver;
        }

        /**
         * Adds a pipe with left-edge x and inclusive safe vertical gap [gapStart, gapEnd]; pipe width fixed at 2.
         * @param x the x-coordinate of the pipe
         * @param gapStart the start of the gap on the pipe
         * @param gapEnd the end of the gap on the pipe
         */
        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        /**
         * Returns the current number of pipes in the collection.
         * @return the number of pipes
         */
        public int getPipeCount() {
            return pipes.size();
        }
    }

    /**
     * Pipe represents a pipe in the Flappy Bird game.
     */
    public static class Pipe {
        int x;
        int gapStart;
        int gapEnd;
        boolean scored;

        Pipe(int x, int gapStart, int gapEnd) {
            this.x = x;
            this.gapStart = gapStart;
            this.gapEnd = gapEnd;
            this.scored = false;
        }
    }
}