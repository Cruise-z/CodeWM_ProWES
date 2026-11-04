/**
 * Game class orchestrates the main game loop and manages all game components.
 * It handles the game lifecycle including bird movement, pipe generation and movement,
 * collision detection, and score tracking.
 */
public class Game {
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe entity in the game */
    private Pipe pipe;
    
    /** Collision detector for detecting game collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /** Default game width */
    private static final int GAME_WIDTH = 400;
    
    /** Default game height */
    private static final int GAME_HEIGHT = 400;
    
    /**
     * Constructor initializes all game components
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop
     */
    public void startGame() {
        this.isRunning = true;
        
        // Game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate new pipe if current pipe is off screen
            if (pipe.isOffScreen()) {
                pipe.generate();
            }
            
            // Check if bird has passed the pipe and update score
            if (pipe.isPassed(bird.getXPosition())) {
                scoreBoard.updateScore();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, new Pipe[]{pipe})) {
                this.isRunning = false;
            }
            
            // For demonstration purposes, we'll break after one iteration
            // In a real implementation, this would run continuously until game over
            break;
        }
    }
    
    /**
     * Gets the current score
     * 
     * @return current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Gets the bird's current position
     * 
     * @return bird's y-position
     */
    public int getBirdYPosition() {
        return bird.getYPosition();
    }
    
    /**
     * Gets the pipe's current position
     * 
     * @return pipe's x-position
     */
    public int getPipeXPosition() {
        return pipe.getXPosition();
    }
    
    /**
     * Makes the bird flap upward
     */
    public void flap() {
        bird.flap();
    }
}