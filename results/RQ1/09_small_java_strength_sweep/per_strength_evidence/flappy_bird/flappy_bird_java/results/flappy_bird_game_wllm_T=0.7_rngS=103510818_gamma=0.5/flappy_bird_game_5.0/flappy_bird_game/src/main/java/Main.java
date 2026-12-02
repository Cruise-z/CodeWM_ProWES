import java.util.ArrayList;
import java.util.List;

class Main {
    public static class Pipe {
        private int x;
        private int gapStart;
        private int gapEnd;
        private boolean scored;

        Pipe(int x, int gapStart, int gapEnd) {
            this.x = x;
            this.gapStart = gapStart;
            this.gapEnd = gapEnd;
            this.scored = false;
        }
    }

    public static class Game {
        private final List<Pipe> pipes = new ArrayList<>();
        private int birdX;
        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;
        
        private static final int DEFAULT_BIRD_X = 5;
        private static final int DEFAULT_BIRD_Y = 50;
        private static final int DEFAULT_VY = 0;
        private static final int DEFAULT_SCORE = 0;
        private static final int DEFAULT_BIRD_SPEED_Y_INCREASE = 1;
        private static final int DEFAULT_FLAP_SPEED_Y_DECREASE = 5;
        private static final int DEFAULT_PIPE_WIDTH = 2;
        private static final int DEFAULT_PIPES_SPEED_LEFT = 1;

        public Game() {
            reset();
        }
    
        public void reset() {
            this.birdX = DEFAULT_BIRD_X;
            this.birdY = DEFAULT_BIRD_Y;
            this.vy = DEFAULT_VY;
            this.score = DEFAULT_SCORE;
            this.gameOver = false;
            this.pipes.clear();
        }
    
        public void flap() {
            if (!gameOver) {
                this.vy -= DEFAULT_FLAP_SPEED_Y_DECREASE;
            }
        }
    
        public void tick() {
            if (gameOver) {
                return;
            }
            
            tickGravityMove();
            movePipes();
            if (!gameOver) {
                checkCollision();
                updateScore();
            }
        }
    
        private void tickGravityMove() {
            if (!gameOver) {
                this.birdY += this.vy;
                this.vy += DEFAULT_BIRD_SPEED_Y_INCREASE;
            }
        }
    
        private void movePipes() {
            for (Pipe pipe : this.pipes) {
                pipe.x -= DEFAULT_PIPES_SPEED_LEFT;
            }
        }
    
        private boolean isBirdInGap(Pipe pipe) {
            return this.birdY >= pipe.gapStart && this.birdY <= pipe.gapEnd;
        }
    
        private boolean isBirdInCollisionBounds(int pipeX) {
            return this.birdX + 0 <= pipeX + (DEFAULT_PIPE_WIDTH - 1)
                    && this.birdX + 0 >= pipeX;
        }
    
        private void checkCollision() {
            for (Pipe pipe : this.pipes) {
                if (isBirdInCollisionBounds(pipe.x) && !isBirdInGap(pipe)) {
                    this.gameOver = true;
                    return;
                }
            }
        }
    
        private boolean isPipePassedBirdX(Pipe pipe) {
            return pipe.x + (DEFAULT_PIPE_WIDTH - 1) < this.birdX;
        }
    
        private boolean isPipeNotAlreadyScored(Pipe pipe) {
            return !pipe.scored;
        }
    
        private void markPipeScored(Pipe pipe) {
            pipe.scored = true;
            score += 1;
        }
    
        private void handleScoreIncrement(Pipe pipe) {
            if (isPipePassedBirdX(pipe) && isPipeNotAlreadyScored(pipe)) {
                markPipeScored(pipe);
            }
        }
    
        private void updateScore() {
            for (Pipe pipe : this.pipes) {
                if (!gameOver) {
                    handleScoreIncrement(pipe);
                }
            }
        }
    
        public int getBirdX() {
            return this.birdX;
        }
    
        public int getBirdY() {
            return this.birdY;
        }
    
        public int getVy() {
            return this.vy;
        }
    
        public int getScore() {
            return this.score;
        }
    
        public boolean isGameOver() {
            return this.gameOver;
        }
    
        public void addPipeAt(int x, int gapStart, int gapEnd) {
            if (!gameOver) {
                this.pipes.add(new Pipe(x, gapStart, gapEnd));
            }
        }
    
        public int getPipeCount() {
            return this.pipes.size();
        }
    }
    
    public static void main(String[] args) {}
}