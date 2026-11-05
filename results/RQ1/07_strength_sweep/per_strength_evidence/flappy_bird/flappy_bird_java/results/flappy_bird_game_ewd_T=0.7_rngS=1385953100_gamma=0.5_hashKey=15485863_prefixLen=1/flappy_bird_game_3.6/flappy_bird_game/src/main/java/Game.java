/**
 * Orchestrates the Flappy Bird game logic.
 * Manages the game lifecycle, bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** Default screen height */
    private static final int DEFAULT_SCREEN_HEIGHT = 600;
    
    /** Default screen width */
    private static final int DEFAULT_SCREEN_WIDTH = 400;
    
    /** Default minimum pipe height */
    private static final int DEFAULT_MIN_PIPE_HEIGHT = 50;
    
    /** Default maximum pipe height */
    private static final int DEFAULT_MAX_PIPE_HEIGHT = 300;
    
    /** Default gap between pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /** Default pipe speed */
    private static final int DEFAULT_PIPE_SPEED = 3;
    
    /** Default pipe generation interval */
    private static final int DEFAULT_PIPE_GENERATION_INTERVAL = 150;
    
    /** Game screen height */
    private int screenHeight;
    
    /** Game screen width */
    private int screenWidth;
    
    /** Minimum allowed pipe height */
    private int minPipeHeight;
    
    /** Maximum allowed pipe height */
    private int maxPipeHeight;
    
    /** Gap size between pipes */
    private int gapSize;
    
    /** Speed of pipes */
    private int pipeSpeed;
    
    /** Interval between pipe generations */
    private int pipeGenerationInterval;
    
    /** The bird in the game */
    private Bird bird;
    
    /** The pipe in the game */
    private Pipe pipe;
    
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if game is running */
    private boolean isRunning;
    
    /** Counter for pipe generation */
    private int pipeGenerationCounter;
    
    /**
     * Constructs a new Game with default settings.
     */
    public Game() {
        this.screenHeight = DEFAULT_SCREEN_HEIGHT;
        this.screenWidth = DEFAULT_SCREEN_WIDTH;
        this.minPipeHeight = DEFAULT_MIN_PIPE_HEIGHT;
        this.maxPipeHeight = DEFAULT_MAX_PIPE_HEIGHT;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.pipeSpeed = DEFAULT_PIPE_SPEED;
        this.pipeGenerationInterval = DEFAULT_PIPE_GENERATION_INTERVAL;
        
        this.bird = new Bird();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize pipe with default values
        this.pipe = new Pipe();
        
        this.isRunning = false;
        this.pipeGenerationCounter = 0;
    }
    
    /**
     * Starts the game loop.
     * Initializes game state and begins the main game cycle.
     */
    public void startGame() {
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate new pipe periodically
            pipeGenerationCounter++;
            if (pipeGenerationCounter >= pipeGenerationInterval) {
                pipe.generate(screenHeight, minPipeHeight, maxPipeHeight);
                pipeGenerationCounter = 0;
            }
            
            // Check if bird has passed the pipe
            if (pipe.hasPassedBird(bird.getXPosition())) {
                scoreBoard.updateScore();
                pipe.markAsPassed();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe, screenHeight)) {
                isRunning = false;
            }
            
            // Check if bird hits the ground or ceiling
            if (bird.getYPosition() >= screenHeight || bird.getYPosition() <= 0) {
                isRunning = false;
            }
            
            // Remove pipe when off screen
            if (pipe.isOffScreen()) {
                pipe.generate(screenHeight, minPipeHeight, maxPipeHeight);
            }
            
            // Small delay to control game speed (simulated)
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        
        // Game over logic can be added here if needed
        System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
    }
}