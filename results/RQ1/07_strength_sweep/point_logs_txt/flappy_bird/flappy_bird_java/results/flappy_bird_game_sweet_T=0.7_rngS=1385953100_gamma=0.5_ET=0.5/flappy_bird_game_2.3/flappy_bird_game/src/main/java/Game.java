/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class handles the game lifecycle, including bird movement, pipe management,
 * collision detection, and score updates.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    /** The pipe obstacle in the game */
    private Pipe pipe;
    /** Detector for collision events */
    private CollisionDetector collisionDetector;
    /** Manager for game score */
    private ScoreBoard scoreBoard;
    
    /**
     * Constructs a new Game instance with default game entities.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }
    
    /**
     * Starts the game loop.
     * This method orchestrates the game flow by calling the necessary methods
     * to update game state and check for collisions.
     */
    public void startGame() {
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Generate a new pipe if the current one has moved off-screen
        if (pipe.getXPosition() + pipe.getWidth() < 0) {
            pipe.generate();
        }
        
        // Check for collisions
        boolean collision = collisionDetector.detectCollision(bird, pipe);
        
        // Update score if bird passes the pipe
        if (!pipe.hasPassedBird() && bird.getXPosition() > pipe.getXPosition() + pipe.getWidth()) {
            scoreBoard.updateScore();
            pipe.setPassedBird(true);
        }
        
        // Handle game over condition
        if (collision) {
            System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
            // In a real implementation, this would trigger game over logic
        }
    }
}