/**
 * Game class orchestrates the Flappy Bird game logic.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The list of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** The width of the game window */
    private static final int WINDOW_WIDTH = 800;
    
    /** The height of the game window */
    private static final int WINDOW_HEIGHT = 600;
    
    /** The interval at which pipes are generated */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** The current frame count for pipe generation */
    private int frameCount;

    /**
     * Constructor to initialize the game components.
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
     * This method runs the core game logic including bird movement,
     * pipe movement and generation, collision detection, and scoring.
     */
    public void startGame() {
        // Initialize the first pipe
        pipes.add(new Pipe(WINDOW_WIDTH));
        
        // Main game loop simulation
        // In a real implementation, this would be replaced with a proper game loop
        // that runs at a fixed frame rate
        for (int i = 0; i < 1000; i++) { // Simulate 1000 game frames
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes at intervals
            frameCount++;
            if (frameCount % PIPE_GENERATION_INTERVAL == 0) {
                pipes.add(new Pipe(WINDOW_WIDTH));
            }
            
            // Remove pipes that are off screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
                break;
            }
            
            // Update score for passed pipes
            updateScoreForPassedPipes();
        }
    }
    
    /**
     * Updates the score when the bird passes through a pipe.
     * This method checks if the bird has passed a pipe and updates the score accordingly.
     */
    private void updateScoreForPassedPipes() {
        // Check if the bird has passed any pipes
        for (Pipe pipe : pipes) {
            // Simple logic to detect if bird has passed the pipe
            // This assumes bird moves from left to right and we track pipe passage
            if (pipe.getX() + pipe.getWidth() < bird.getX()) {
                scoreBoard.updateScore();
            }
        }
    }
}