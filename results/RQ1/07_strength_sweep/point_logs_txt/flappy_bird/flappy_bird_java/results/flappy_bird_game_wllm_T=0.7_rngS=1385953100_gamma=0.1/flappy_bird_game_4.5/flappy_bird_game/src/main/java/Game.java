/**
 * Game class orchestrates the Flappy Bird game logic.
 * This class manages the game lifecycle, including bird movement,
 * pipe generation and movement, collision detection, and score updates.
 */
public class Game {
    /** Default game width */
    private static final int GAME_WIDTH = 400;
    /** Default game height */
    private static final int GAME_HEIGHT = 400;
    
    /** The bird entity in the game */
    private Bird bird;
    /** The pipe entity in the game */
    private Pipe pipe;
    /** Collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    /** Score board for tracking the player's score */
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
     * Start the Flappy Bird game.
     * This method contains the main game loop and orchestrates all game activities.
     */
    public void startGame() {
        // In a real implementation, this would contain the main game loop
        // For now, we'll just demonstrate the basic orchestration
        
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Generate a new pipe if needed
        if (pipe.isOffScreen()) {
            pipe.generate();
        }
        
        // Check for collision
        if (collisionDetector.detectCollision(bird, pipe)) {
            // Handle collision (in a real game, this would end the game)
            System.out.println("Collision detected!");
        }
        
        // Update score if bird passes the pipe
        if (!pipe.isPassed() && bird.getXPosition() > pipe.getXPosition() + pipe.getPipeWidth()) {
            scoreBoard.updateScore();
            pipe.markAsPassed();
        }
        
        // Print current game state for demonstration
        System.out.println("Bird position: (" + bird.getXPosition() + ", " + bird.getYPosition() + ")");
        System.out.println("Pipe position: (" + pipe.getXPosition() + ", " + pipe.getTopPipeHeight() + ")");
        System.out.println("Score: " + scoreBoard.getScore());
    }
}