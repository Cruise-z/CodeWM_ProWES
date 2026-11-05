/**
 * Game class orchestrates the Flappy Bird game logic.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** Default game window height */
    private static final int DEFAULT_WINDOW_HEIGHT = 600;
    
    /** Default game window width */
    private static final int DEFAULT_WINDOW_WIDTH = 400;
    
    /** Bird instance for game play */
    private Bird bird;
    
    /** Pipe instance for game obstacles */
    private Pipe pipe;
    
    /** Collision detector for game over conditions */
    private CollisionDetector collisionDetector;
    
    /** Score board for tracking player's score */
    private ScoreBoard scoreBoard;
    
    /** Game window height */
    private int windowHeight;
    
    /** Game window width */
    private int windowWidth;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /**
     * Constructor initializes the game with default settings.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.windowHeight = DEFAULT_WINDOW_HEIGHT;
        this.windowWidth = DEFAULT_WINDOW_WIDTH;
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop.
     * This method initializes the game state and begins the game cycle.
     */
    public void startGame() {
        // Initialize the first pipe
        pipe.generate(windowHeight);
        
        // Mark game as running
        isRunning = true;
        
        // Game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe when the current one moves off screen
            if (pipe.getXPosition() + pipe.getPipeWidth() < 0) {
                pipe = new Pipe(); // Create a new pipe
                pipe.generate(windowHeight);
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                // Game over logic would go here
                isRunning = false;
                break;
            }
            
            // Check if bird passed the pipe
            if (!pipe.isPassed() && bird.getXPosition() > pipe.getXPosition() + pipe.getPipeWidth()) {
                pipe.setPassed(true);
                scoreBoard.updateScore();
            }
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Makes the bird flap.
     * This method is called when the player triggers the flap action.
     */
    public void flap() {
        bird.flap();
    }
    
    /**
     * Gets the current score.
     * 
     * @return The current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Gets the bird's current position.
     * 
     * @return The bird's y position
     */
    public int getBirdYPosition() {
        return bird.getYPosition();
    }
    
    /**
     * Gets the pipe's current position.
     * 
     * @return The pipe's x position
     */
    public int getPipeXPosition() {
        return pipe.getXPosition();
    }
}