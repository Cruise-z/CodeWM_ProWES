/**
 * Game orchestrates the core game logic for Flappy Bird.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game. */
    private Bird bird;
    
    /** The list of pipes currently in the game. */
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
     * This method orchestrates the game flow including bird movement,
     * pipe movement/generation, collision detection, and score updates.
     */
    public void startGame() {
        // Game loop simulation
        for (int i = 0; i < 100; i++) { // Simulate 100 game ticks for demonstration
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes periodically
            if (i % PIPE_GENERATION_INTERVAL == 0) {
                pipes.add(new Pipe(INITIAL_PIPE_X));
            }
            
            // Remove pipes that are off-screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes, GROUND_Y)) {
                System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
                break;
            }
            
            // Update score when bird passes pipes
            // Note: This is a simplified implementation for demo purposes
            // In a real game, this would need more sophisticated logic
            for (Pipe pipe : pipes) {
                // Simplified scoring logic - assuming bird passes the first pipe
                if (pipe.getXPosition() + pipe.getPipeWidth() < 0) {
                    scoreBoard.updateScore();
                }
            }
            
            // Print current state for debugging
            System.out.println("Bird Y: " + bird.getYPosition() + ", Score: " + scoreBoard.getScore());
        }
    }
}