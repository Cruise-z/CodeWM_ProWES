/**
 * Orchestrates the Flappy Bird game logic.
 * Manages the game lifecycle, bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** Default game window height */
    private static final int DEFAULT_WINDOW_HEIGHT = 600;
    
    /** Default game window width */
    private static final int DEFAULT_WINDOW_WIDTH = 400;
    
    /** Default ground level position */
    private static final int DEFAULT_GROUND_LEVEL = 550;
    
    /** Default ceiling level position */
    private static final int DEFAULT_CEILING_LEVEL = 0;
    
    /** Default gap size between pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /** Default pipe speed */
    private static final int DEFAULT_PIPE_SPEED = 3;
    
    /** Default pipe width */
    private static final int DEFAULT_PIPE_WIDTH = 50;
    
    /** The bird in the game */
    private Bird bird;
    
    /** List of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** Collision detector for checking game collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    
    /** Game window height */
    private int windowHeight;
    
    /** Game window width */
    private int windowWidth;
    
    /** Ground level position */
    private int groundLevel;
    
    /** Ceiling level position */
    private int ceilingLevel;
    
    /** Gap size between pipes */
    private int gapSize;
    
    /** Pipe speed */
    private int pipeSpeed;
    
    /** Pipe width */
    private int pipeWidth;
    
    /** Flag indicating if game is over */
    private boolean gameOver;
    
    /**
     * Constructs a new Game with default settings.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.windowHeight = DEFAULT_WINDOW_HEIGHT;
        this.windowWidth = DEFAULT_WINDOW_WIDTH;
        this.groundLevel = DEFAULT_GROUND_LEVEL;
        this.ceilingLevel = DEFAULT_CEILING_LEVEL;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.pipeSpeed = DEFAULT_PIPE_SPEED;
        this.pipeWidth = DEFAULT_PIPE_WIDTH;
        this.gameOver = false;
    }
    
    /**
     * Starts the game loop.
     * Initializes the game state and runs the main game loop.
     */
    public void startGame() {
        // Initialize the first pipe
        generateNewPipe();
        
        // Main game loop simulation
        while (!gameOver) {
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes periodically
            if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getXPosition() < 200) {
                generateNewPipe();
            }
            
            // Remove pipes that have moved off screen
            removeOffScreenPipes();
            
            // Check for passing pipes and update score
            checkAndScorePassedPipes();
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                gameOver = true;
            }
            
            // Small delay to control game speed (simulated)
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Generates a new pipe with random heights.
     */
    private void generateNewPipe() {
        int topPipeHeight = 50 + (int)(Math.random() * (windowHeight - gapSize - 100));
        int bottomPipeHeight = windowHeight - topPipeHeight - gapSize;
        
        Pipe newPipe = new Pipe(windowWidth, gapSize, pipeSpeed, topPipeHeight, bottomPipeHeight);
        pipes.add(newPipe);
    }
    
    /**
     * Removes pipes that have moved off the screen.
     */
    private void removeOffScreenPipes() {
        pipes.removeIf(pipe -> pipe.isOffScreen(windowWidth));
    }
    
    /**
     * Checks for passed pipes and updates the score accordingly.
     */
    private void checkAndScorePassedPipes() {
        for (Pipe pipe : pipes) {
            if (pipe.hasPassed(bird.getXPosition()) && !pipe.isPassed()) {
                scoreBoard.updateScore();
                pipe.markAsPassed();
            }
        }
    }
    
    /**
     * Makes the bird flap upward.
     */
    public void flap() {
        bird.flap();
    }
    
    /**
     * Gets the current score.
     *
     * @return current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Checks if the game is over.
     *
     * @return true if game is over, false otherwise
     */
    public boolean isGameOver() {
        return gameOver;
    }
}