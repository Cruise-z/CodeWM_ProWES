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
     * This method contains the core game logic execution.
     */
    public void startGame() {
        // Initialize the first pipe
        pipes.add(new Pipe(WINDOW_WIDTH));
        
        // Game loop simulation
        while (true) {
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes periodically
            frameCount++;
            if (frameCount % PIPE_GENERATION_INTERVAL == 0) {
                pipes.add(new Pipe(WINDOW_WIDTH));
            }
            
            // Remove pipes that are off screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                break; // End the game on collision
            }
            
            // Update score for pipes passed
            updateScoreForPassedPipes();
            
            // For demonstration purposes, we'll simulate a delay
            try {
                Thread.sleep(16); // ~60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the score when the bird passes through a pipe.
     * This method checks if the bird has passed any pipes and updates the score accordingly.
     */
    private void updateScoreForPassedPipes() {
        // For each pipe, check if the bird has passed it
        for (Pipe pipe : pipes) {
            // Assuming bird passes the pipe when its x coordinate crosses the pipe's x coordinate
            if (pipe.getX() + pipe.getWidth() < bird.getX() && !pipe.isOffScreen()) {
                scoreBoard.updateScore();
            }
        }
    }
}