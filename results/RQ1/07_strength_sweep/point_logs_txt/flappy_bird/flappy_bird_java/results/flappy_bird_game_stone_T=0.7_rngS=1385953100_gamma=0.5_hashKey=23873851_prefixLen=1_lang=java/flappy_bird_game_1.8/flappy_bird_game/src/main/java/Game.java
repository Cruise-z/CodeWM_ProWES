/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including bird movement, pipe management,
 * collision detection, and score tracking.
 */
public class Game {
    /** The bird in the game */
    private Bird bird;
    /** The pipe in the game */
    private Pipe pipe;
    /** Collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    /** Score board for managing the score */
    private ScoreBoard scoreBoard;

    /**
     * Constructor for Game class.
     * Initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }

    /**
     * Starts the game loop.
     * This method runs the main game logic including updating positions,
     * checking collisions, and updating the score.
     */
    public void startGame() {
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate a basic game flow
        
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Generate a new pipe if the current one is off screen
        if (pipe.isOffScreen()) {
            pipe.generate();
        }
        
        // Check for collisions
        if (collisionDetector.detectCollision(bird, pipe)) {
            // Handle collision (in a real game, this might end the game)
            System.out.println("Collision detected!");
        }
        
        // Update score (for demonstration, we'll just increment)
        // In a real implementation, this would happen when the bird passes through a pipe
        scoreBoard.updateScore();
        
        // Print current game state
        System.out.println("Bird Position: (" + bird.getXPosition() + ", " + bird.getYPosition() + ")");
        System.out.println("Pipe Position: " + pipe.getXPosition());
        System.out.println("Score: " + scoreBoard.getScore());
    }
}