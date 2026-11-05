/**
 * Game orchestrates the main game loop and manages the state of all game components.
 * This class coordinates the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird object representing the player's character. */
    private Bird bird;
    
    /** The list of pipes currently on screen. */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking game collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score. */
    private ScoreBoard scoreBoard;
    
    /** The ground level for collision detection. */
    private static final double GROUND_LEVEL = 500.0;
    
    /** The ceiling level for collision detection. */
    private static final double CEILING_LEVEL = 0.0;
    
    /** The interval at which new pipes are generated. */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** The current frame count for pipe generation. */
    private int frameCount;

    /**
     * Constructs a new Game object and initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.frameCount = 0;
    }

    /**
     * Starts the game loop.
     * This method controls the main game flow including bird movement,
     * pipe generation and movement, collision detection, and score updates.
     */
    public void startGame() {
        // Initialize the first pipe
        pipes.add(Pipe.generate());
        
        // Game loop simulation
        for (int i = 0; i < 1000; i++) { // Simulate 1000 frames for testing purposes
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes periodically
            frameCount++;
            if (frameCount % PIPE_GENERATION_INTERVAL == 0) {
                pipes.add(Pipe.generate());
            }
            
            // Remove pipes that have moved off screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes, GROUND_LEVEL, CEILING_LEVEL)) {
                System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
                break;
            }
            
            // Update score when bird passes through pipes
            updateScore();
        }
    }
    
    /**
     * Updates the score when the bird successfully passes through a pipe.
     * This method checks if the bird has passed a pipe and updates the score accordingly.
     */
    private void updateScore() {
        // For simplicity, we'll assume the bird always passes the first pipe
        // In a real implementation, this would check if the bird has passed a pipe
        if (!pipes.isEmpty() && bird.getYPosition() > pipes.get(0).getTopHeight() + pipes.get(0).getGap()) {
            scoreBoard.updateScore();
        }
    }
}