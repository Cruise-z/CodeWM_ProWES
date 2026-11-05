/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** The bird entity in the game. */
    private Bird bird;
    
    /** The list of pipes in the game. */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score. */
    private ScoreBoard scoreBoard;
    
    /** The ground Y coordinate for collision detection. */
    private static final double GROUND_Y = 500.0;
    
    /** The initial X position for pipes. */
    private static final double INITIAL_PIPE_X = 400.0;
    
    /** The interval at which new pipes are generated. */
    private static final int PIPE_GENERATION_INTERVAL = 150;

    /**
     * Creates a new game instance with initialized components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        // Initialize with one pipe
        this.pipes.add(new Pipe(INITIAL_PIPE_X));
    }

    /**
     * Starts the game loop.
     * This method runs the core game logic including bird movement,
     * pipe movement and generation, collision detection, and score updates.
     */
    public void startGame() {
        // In a real implementation, this would contain a game loop
        // For this exercise, we'll simulate a single frame of gameplay
        
        // Move the bird
        bird.move();
        
        // Move all pipes
        for (Pipe pipe : pipes) {
            pipe.move();
        }
        
        // Generate new pipes as needed
        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getXPosition() < INITIAL_PIPE_X - PIPE_GENERATION_INTERVAL) {
            pipes.add(new Pipe(INITIAL_PIPE_X));
        }
        
        // Remove pipes that are off screen
        pipes.removeIf(Pipe::isOffScreen);
        
        // Check for collisions
        if (collisionDetector.detectCollision(bird, pipes, GROUND_Y)) {
            // Handle game over - in a real implementation, this would trigger game over logic
            System.out.println("Game Over!");
            return;
        }
        
        // Update the score
        scoreBoard.updateScore(pipes, 0); // Bird x-position is always 0 in this simplified version
        
        // Print current state for debugging
        System.out.println("Bird Y: " + bird.getYPosition() + ", Score: " + scoreBoard.getScore());
    }
}