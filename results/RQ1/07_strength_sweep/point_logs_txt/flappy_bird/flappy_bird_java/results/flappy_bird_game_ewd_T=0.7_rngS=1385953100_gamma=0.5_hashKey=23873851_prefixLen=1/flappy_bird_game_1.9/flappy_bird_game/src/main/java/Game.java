/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** The bird in the game */
    private Bird bird;
    
    /** The pipe in the game */
    private Pipe pipe;
    
    /** Collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /** Default game speed */
    private static final int DEFAULT_SPEED = 3;
    
    /** Game speed */
    private final int speed;

    /**
     * Constructor for Game class.
     * Initializes all game components with default values.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = true;
        this.speed = DEFAULT_SPEED;
    }

    /**
     * Starts the game loop.
     * This method runs the main game logic until the game ends.
     */
    public void startGame() {
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate basic interactions
        simulateGameStep();
    }
    
    /**
     * Simulates one step of the game logic.
     * This includes moving the bird, moving the pipe, checking collisions,
     * and updating the score.
     */
    private void simulateGameStep() {
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Generate a new pipe if the current one is off screen
        if (pipe.isOffScreen()) {
            pipe.generate();
        }
        
        // Check for collision
        boolean collision = collisionDetector.detectCollision(bird, pipe);
        
        // Update score if bird passes the pipe
        scoreBoard.updateScore(pipe);
        
        // In a real implementation, we would handle game over conditions here
        // For now, we just print some information
        System.out.println("Bird position: (" + bird.getXPosition() + ", " + bird.getYPosition() + ")");
        System.out.println("Pipe position: " + pipe.getXPosition());
        System.out.println("Score: " + scoreBoard.getScore());
    }
}