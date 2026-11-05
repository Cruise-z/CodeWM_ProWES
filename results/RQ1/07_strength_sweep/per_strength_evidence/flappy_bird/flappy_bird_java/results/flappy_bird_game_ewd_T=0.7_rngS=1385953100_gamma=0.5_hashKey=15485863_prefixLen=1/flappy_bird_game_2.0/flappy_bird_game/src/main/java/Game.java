/**
 * Orchestrates the Flappy Bird game logic.
 * Manages the game lifecycle, bird movement, pipe generation and movement,
 * collision detection, and score updates.
 */
public class Game {
    /** Default screen height */
    private static final int DEFAULT_SCREEN_HEIGHT = 500;
    
    /** Default screen width */
    private static final int DEFAULT_SCREEN_WIDTH = 400;
    
    /** Default minimum pipe height */
    private static final int DEFAULT_MIN_PIPE_HEIGHT = 50;
    
    /** Default maximum pipe height */
    private static final int DEFAULT_MAX_PIPE_HEIGHT = 350;
    
    /** Game screen height */
    private int screenHeight;
    
    /** Game screen width */
    private int screenWidth;
    
    /** Minimum pipe height */
    private int minPipeHeight;
    
    /** Maximum pipe height */
    private int maxPipeHeight;
    
    /** The bird in the game */
    private Bird bird;
    
    /** The pipe in the game */
    private Pipe pipe;
    
    /** Collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /**
     * Constructs a new Game with default settings.
     */
    public Game() {
        this.screenHeight = DEFAULT_SCREEN_HEIGHT;
        this.screenWidth = DEFAULT_SCREEN_WIDTH;
        this.minPipeHeight = DEFAULT_MIN_PIPE_HEIGHT;
        this.maxPipeHeight = DEFAULT_MAX_PIPE_HEIGHT;
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop.
     * Initializes the game state and begins the main game cycle.
     */
    public void startGame() {
        isRunning = true;
        
        // Initialize the first pipe
        pipe.generate(screenHeight, minPipeHeight, maxPipeHeight);
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Check if pipe is off screen, if so, generate a new one
            if (pipe.isOffScreen(screenWidth)) {
                pipe.generate(screenHeight, minPipeHeight, maxPipeHeight);
                scoreBoard.updateScore();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe, screenHeight)) {
                isRunning = false;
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
     * @return the current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Gets the bird's current position.
     *
     * @return the bird's y position
     */
    public int getBirdYPosition() {
        return bird.getYPosition();
    }
    
    /**
     * Gets the pipe's current position.
     *
     * @return the pipe's x position
     */
    public int getPipeXPosition() {
        return pipe.getXPosition();
    }
}