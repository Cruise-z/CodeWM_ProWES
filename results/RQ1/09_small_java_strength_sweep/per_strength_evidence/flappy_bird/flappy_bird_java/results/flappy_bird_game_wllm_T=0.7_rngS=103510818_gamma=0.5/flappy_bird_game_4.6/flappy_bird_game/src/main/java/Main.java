import java.util.ArrayList;
import java.util.List;

class Main {
    public static void main(String[] args) {
        // Starts and returns without reading input or opening a GUI.
    }

    public static class Game {
        private final List<Pipe> pipes = new ArrayList<>();

        private int birdX;
        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;

        private static final int PIPE_WIDTH = 2;
        private static final int SPEED = 1;

        // A02 | Main.Game | public Game()
        public Game() {
            reset();
        }

        // A03 | Main.Game | public void reset()
        public void reset() {
            birdX = 5;
            birdY = 50;
            vy = 0;
            score = 0;
            gameOver = false;
            pipes.clear();
        }

        // A04 | Main.Game | public void flap()
        public void flap() {
            vy = -5;
        }

        // A05 | Main.Game | public void tick()
        public void tick() {
            if (!gameOver) {
                tickGravityMove();
                movePipes();
                checkCollision();
                updateScore();
            }
        }

        // A06 | Main.Game | public int getBirdX()
        public int getBirdX() {
            return birdX;
        }

        // A07 | Main.Game | public int getBirdY()
        public int getBirdY() {
            return birdY;
        }

        // A08 | Main.Game | public int getVy()
        public int getVy() {
            return vy;
        }

        // A09 | Main.Game | public int getScore()
        public int getScore() {
            return score;
        }

        // A10 | Main.Game | public boolean isGameOver()
        public boolean isGameOver() {
            return gameOver;
        }

        // A11 | Main.Game | public void addPipeAt(int x, int gapStart, int gapEnd)
        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        // A12 | Main.Game | public int getPipeCount()
        public int getPipeCount() {
            return pipes.size();
        }

        private void tickGravityMove() {
            vy += 1;          // Apply gravity (+1 to vy)
            birdY += vy;        // Move bird vertically by vy
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                if (pipe.x + PIPE_WIDTH > getBirdX() && pipe.x < getBirdX() + 1) {    // Horizontal overlap
                    if (getBirdY() < pipe.gapStart || getBirdY() > pipe.gapEnd) {     // Vertical overlap
                        gameOver = true;    // Collision detected
                    }
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                if (pipe.x + PIPE_WIDTH < getBirdX() && !pipe.scored) {
                    pipe.scored = true;    // Mark pipe as scored to prevent re-scoring in later ticks
                    score++;             // Increase score when the pipe passes the bird
                }
            }
        }
    }

    public static class Pipe {
        private int x;
        private int gapStart;
        private int gapEnd;
        private boolean scored;

        // A02 | Main.Game | public Pipe()
        public Pipe(int x, int gapStart, int gapEnd) {
            this.x = x;
            this.gapStart = gapStart;
            this.gapEnd = gapEnd;
            this.scored = false;
        }
    }
}