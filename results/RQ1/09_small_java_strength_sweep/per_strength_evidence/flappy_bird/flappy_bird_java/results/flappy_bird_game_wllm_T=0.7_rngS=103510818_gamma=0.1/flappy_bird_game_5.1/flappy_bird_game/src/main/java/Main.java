
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Construct and demonstrate a Game instance
        Game game = new Game();
        
        // Example demo ticks
        game.tick();
        game.tick();
        
        // Example demo getters
        System.out.println("Bird Y: " + game.getBirdY());
        System.out.println("Score: " + game.getScore());
        System.out.println("Game Over: " + game.isGameOver());
    }

    public static class Game {
        private final List<Pipe> pipes = new ArrayList<>();
        private int birdX;
        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;
        private static final int INITIAL_BIRD_X = 5;
        private static final int INITIAL_BIRD_Y = 50;
        private static final int INITIAL_VY = 0;
        private static final int INITIAL_SCORE = 0;
        private static final int INITIAL_GAME_OVER = false;
        private static final int GRAVITY = 1;
        private static final int PIPE_WIDTH = 2;
        private static final int SPEED = 1;

        public Game() {
            reset();
        }

        public void reset() {
            birdX = INITIAL_BIRD_X;
            birdY = INITIAL_BIRD_Y;
            vy = INITIAL_VY;
            score = INITIAL_SCORE;
            gameOver = INITIAL_GAME_OVER;
            pipes.clear();
        }

        public void flap() {
            vy = -5;
        }

        public void tick() {
            if (gameOver) {
                return;
            }

            tickGravityMove();
            movePipes();
            checkCollision();
            updateScore();
        }

        private void tickGravityMove() {
            vy += GRAVITY;
            birdY += vy;
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                // Check horizontal overlap at the leading edge of the bird
                if (pipe.x <= birdX && birdX <= pipe.x + PIPE_WIDTH - 1) {
                    // Check vertical overlap outside the gap
                    if (birdY < pipe.gapStart || birdY > pipe.gapEnd) {
                        gameOver = true;
                        break;
                    }
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                // Check the trailing edge has passed the bird
                if (!pipe.scored && pipe.x + PIPE_WIDTH - 1 < birdX) {
                    pipe.scored = true;
                    score++;
                    break;
                }
            }
        }

        public int getBirdX() {
            return birdX;
        }

        public int getBirdY() {
            return birdY;
        }

        public int getVy() {
            return vy;
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        public int getPipeCount() {
            return pipes.size();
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