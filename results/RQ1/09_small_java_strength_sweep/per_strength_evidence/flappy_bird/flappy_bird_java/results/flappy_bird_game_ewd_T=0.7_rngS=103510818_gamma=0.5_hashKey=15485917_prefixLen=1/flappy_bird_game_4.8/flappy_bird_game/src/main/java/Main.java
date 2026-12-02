import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Game game = new Game();
        // Demonstrate the basic operations
        game.flap();
        game.tick();
        System.out.println("Flap and one tick: Vy = " + game.getVy() + ", birdY = " + game.getBirdY());
        
        // Reset the game
        game.reset();
        System.out.println("Reset: Vy = " + game.getVy() + ", birdY = " + game.getBirdY());

        // Collision test
        game.addPipeAt(6, 0, 10);
        game.tick();
        System.out.println("Collision with pipe at x=6, gap=0-10, after tick: isGameOver = " + game.isGameOver());
        
        // Scoring test
        game.reset();
        game.addPipeAt(5, 0, 100);
        game.tick();
        game.tick();
        System.out.println("Scoring pipe at x=5, gap=0-100, after two ticks: score = " + game.getScore() + ", isGameOver = " + game.isGameOver());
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
            reset();
        }

        public void reset() {
            birdX = 5;
            birdY = 50;
            vy = 0;
            score = 0;
            gameOver = false;
            pipes.clear();
        }

        public void flap() {
            vy = -5;
        }

        public void tick() {
            if (!gameOver) {
                tickGravityMove();
                moveBird();
                movePipes();
                checkCollision();
                if (!gameOver) {
                    updateScore();
                }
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
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                int leftBound = pipe.x;
                int rightBound = pipe.x + PIPE_WIDTH - 1;
                boolean horizontalOverlap = (birdX >= leftBound && birdX <= rightBound) || (birdX + 0 /* bird width */ >= leftBound && birdX + 0 <= rightBound);
                boolean verticalSafe = (birdY >= pipe.gapStart) && (birdY <= pipe.gapEnd);

                if (horizontalOverlap && !verticalSafe) {
                    gameOver = true;
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                int trailingEdge = pipe.x + PIPE_WIDTH - 1;
                if (!pipe.scored && trailingEdge == birdX - 0 /* bird width */ ) {
                    score++;
                    pipe.scored = true;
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
            Pipe pipe = new Pipe();
            pipe.x = x;
            pipe.gapStart = gapStart;
            pipe.gapEnd = gapEnd;
            pipe.scored = false;
            pipes.add(pipe);
        }

        public int getPipeCount() {
            return pipes.size();
        }

        public static class Pipe {
            private int x;
            private int gapStart;
            private int gapEnd;
            private boolean scored;
        }
    }
}