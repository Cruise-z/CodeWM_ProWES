/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including starting the game,
 * updating game state, and checking for collisions and scoring.
 */
public class Game {
    /** The bird object in the game */
    private Bird bird;
    /** The pipe object in the game */
    private Pipe pipe;
    /** Collision detector for detecting collisions between bird and pipes */
    private CollisionDetector collisionDetector;
    /** Score board for managing the game score */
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
     * This method initializes the game state and begins the main game loop.
     */
    public void startGame() {
        // Initialize the first pipe
        pipe.generate();
        
        // Game loop - simplified for this implementation
        // In a real implementation, this would be a continuous loop with timing
        // For now, we'll simulate one iteration of the game logic
        
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Check if pipe has moved off screen and generate a new one
        if (pipe.getXPosition() < -pipe.getWidth()) {
            pipe.generate();
            // Update score when bird passes a pipe
            scoreBoard.updateScore();
        }
        
        // Check for collisions
        boolean collision = collisionDetector.detectCollision(bird, pipe);
        
        // In a real implementation, you would handle the collision here
        // For example, stop the game or reset if collision occurs
        if (collision) {
            System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
        } else {
            System.out.println("Score: " + scoreBoard.getScore());
        }
    }
}