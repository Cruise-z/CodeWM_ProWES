
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Construct and demonstrate a Game instance
        Game game = new Game();
        
        // Example of adding a pipe and performing ticks
        game.addPipeAt(6, 0, 10);
        game.tick(); // This should result in a game over as the bird collides with the pipe
        
        // Example of scoring
        game.reset();
        game.addPipeAt(5, 0, 100);
        game.tick(); // First tick, score should remain 0
        game.tick(); // Second tick, score should be 1 as the bird passes the pipe
    }

    public static class Game {
        private final List<Pipe> pipes = new ArrayList<>();
        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;

        private static final int BIRD_X = 5;
        private static final int INITIAL_BIRD_Y = 50;
        private static final int INITIAL_VY = 0;
        private static final int INITIAL_SCORE = 0;
        private static final int INITIAL_GAME_OVER_STATE = false;
        private static final int GRAVITY = 1;
        private static final int PIPE_WIDTH = 2;
        private static final int SPEED = 1;

        public Game() {
            reset();
        }

        public void reset() {
            birdY = INITIAL_BIRD_Y;
            vy = INITIAL_VY;
            score = INITIAL_SCORE;
            gameOver = INITIAL_GAME_OVER_STATE;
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
                // Check horizontal overlap
                if (BIRD_X >= pipe.x && BIRD_X <= pipe.x + PIPE_WIDTH - 1) {
                    // Check vertical overlap
                    if (birdY < pipe.gapStart || birdY > pipe.gapEnd) {
                        gameOver = true;
                        return;
                    }
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                // Check if the trailing edge of the pipe has just passed the bird
                if (!pipe.scored && pipe.x + PIPE_WIDTH - 1 == BIRD_X) {
                    pipe.scored = true;
                    score++;
                    break;
                }
            }
        }

        public int getBirdX() {
            return BIRD_X;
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