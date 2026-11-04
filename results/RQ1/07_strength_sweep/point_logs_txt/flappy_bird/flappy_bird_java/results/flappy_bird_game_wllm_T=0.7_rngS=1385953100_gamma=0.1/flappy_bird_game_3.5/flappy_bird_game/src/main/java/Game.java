/**
 * Game class orchestrates the Flappy Bird game.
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
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    
    /**
     * Constructor for Game class.
     * Initializes the game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }
    
    /**
     * Start the Flappy Bird game.
     * This method runs the main game loop.
     */
    public void startGame() {
        // In a real implementation, this would contain the game loop
        // For now, we'll just demonstrate the basic orchestration
        
        // Move the bird
        bird.move();
        
        // Move the pipes
        pipe.move();
        
        // Generate new pipes if needed
        if (pipe.isOffScreen()) {
            pipe.generate();
        }
        
        // Check for collisions
        boolean collision = collisionDetector.detectCollision(bird, pipe);
        
        // Update score if bird passes through pipe
        // (This is a simplified check - in a real game, this would be more complex)
        if (bird.getXPosition() > pipe.getXPosition() + pipe.getPipeWidth()) {
            scoreBoard.updateScore();
        }
        
        // Print game state for demonstration
        System.out.println("Bird position: (" + bird.getXPosition() + ", " + bird.getYPosition() + ")");
        System.out.println("Pipe position: (" + pipe.getXPosition() + ", " + pipe.getTopPipeHeight() + ")");
        System.out.println("Score: " + scoreBoard.getScore());
        System.out.println("Collision: " + collision);
    }
}