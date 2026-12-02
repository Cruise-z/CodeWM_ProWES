import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // No input handling or GUI, simply return.
    }

    public static class Game {
        private final List<Pipe> pipes = new ArrayList<>();
        private int birdX = 5;
        private int birdY = 50;
        private int vy = 0;
        private int score = 0;
        private boolean gameOver = false;
        private static final int PIPE_WIDTH = 2;
        private static final int SPEED = 1;

        public Game() {
            // Initialize with empty pipe list.
            reset();
        }

        public void reset() {
            // Reset to initial state.
            birdX = 5;
            birdY = 50;
            vy = 0;
            score = 0;
            gameOver = false;
            pipes.clear();
        }

        public void flap() {
            // Flap sets immediate vertical velocity.
            vy = -5;
        }

        public void tick() {
            if (gameOver) {
                return;
            }
            // Apply gravity.
            vy += 1;
            // Bird's vertical movement.
            birdY += vy;
            // Pipes' horizontal movement.
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
            // Detect collision.
            checkCollision();
            // Increment score if applicable.
            updateScore();
        }

        public int getBirdX() {
            // Return the bird's fixed x coordinate.
            return birdX;
        }

        public int getBirdY() {
            // Return the bird's current y position.
            return birdY;
        }

        public int getVy() {
            // Return the bird's current vertical velocity.
            return vy;
        }

        public int getScore() {
            // Return the current game score.
            return score;
        }

        public boolean isGameOver() {
            // Return the game's over status.
            return gameOver;
        }

        public void addPipeAt(int x, int gapStart, int gapEnd) {
            // Add pipe to list with provided attributes.
            Pipe pipe = new Pipe();
            pipe.x = x;
            pipe.gapStart = gapStart;
            pipe.gapEnd = gapEnd;
            pipe.scored = false;
            pipes.add(pipe);
        }

        public int getPipeCount() {
            // Return the count of pipes.
            return pipes.size();
        }

        private void checkCollision() {
            // Detect collision with any pipe.
            for (Pipe pipe : pipes) {
                int pipeLeft = pipe.x;
                int pipeRight = pipe.x + PIPE_WIDTH - 1;
                if (birdX >= pipeLeft && birdX <= pipeRight) {
                    if (birdY < pipe.gapStart || birdY > pipe.gapEnd) {
                        gameOver = true;
                        break;
                    }
                }
            }
            // Additional ground collision (assuming bottom at Y=100).
            if (birdY >= 100) {
                gameOver = true;
            }
            // Additional top collision (assuming top at Y=0).
            if (birdY <= 0) {
                gameOver = true;
            }
        }

        private void updateScore() {
            // Increment score based on pipe passage.
            if (!gameOver) {
                for (Pipe pipe : pipes) {
                    if (pipe.x + PIPE_WIDTH == birdX && !pipe.scored) {
                        pipe.scored = true;
                        score += 1;
                    }
                }
            }
        }

        public static class Pipe {
            public int x;
            public int gapStart;
            public int gapEnd;
            public boolean scored;
        }
    }
}