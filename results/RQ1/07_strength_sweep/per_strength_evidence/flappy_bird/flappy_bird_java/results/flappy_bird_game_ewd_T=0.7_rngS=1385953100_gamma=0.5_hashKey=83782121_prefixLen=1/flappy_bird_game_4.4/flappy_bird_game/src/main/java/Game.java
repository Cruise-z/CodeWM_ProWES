/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, updating game state, and coordinating
 * between different game entities.
 */
public class Game {
    /** The bird object representing the player's character */
    private Bird bird;
    
    /** The list of pipes currently on screen */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking game collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** The game's screen height */
    private static final double SCREEN_HEIGHT = 500.0;
    
    /** The game's screen width */
    private static final double SCREEN_WIDTH = 500.0;
    
    /** The interval between pipe generations */
    private static final double PIPE_GENERATION_INTERVAL = 150.0;
    
    /** The x-coordinate where pipes are generated */
    private static final double PIPE_GENERATION_X = SCREEN_WIDTH;
    
    /** The time since last pipe was generated */
    private double timeSinceLastPipe = 0.0;

    /**
     * Creates a new game instance with initialized components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }

    /**
     * Starts the main game loop.
     * This method controls the game flow and updates all game components.
     */
    public void startGame() {
        // Initialize the first pipe
        pipes.add(Pipe.generate(PIPE_GENERATION_X));
        
        // Main game loop simulation
        while (true) {
            // Update bird position
            bird.move();
            
            // Update all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes periodically
            timeSinceLastPipe += 1.0;
            if (timeSinceLastPipe >= PIPE_GENERATION_INTERVAL) {
                pipes.add(Pipe.generate(PIPE_GENERATION_X));
                timeSinceLastPipe = 0.0;
            }
            
            // Remove pipes that have moved off-screen
            pipes.removeIf(pipe -> pipe.isOffScreen(SCREEN_WIDTH));
            
            // Check for collisions
            boolean collisionDetected = false;
            for (Pipe pipe : pipes) {
                if (collisionDetector.detectCollision(bird, pipe)) {
                    collisionDetected = true;
                    break;
                }
            }
            
            // Check boundary collisions
            if (collisionDetector.detectBoundaryCollision(bird, SCREEN_HEIGHT)) {
                collisionDetected = true;
            }
            
            // If collision is detected, end the game
            if (collisionDetected) {
                System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
                break;
            }
            
            // Update score for pipes passed
            for (Pipe pipe : pipes) {
                // Simple scoring logic: increase score when bird passes a pipe
                // This assumes bird always moves right and pipes move left
                // For simplicity, we just check if the bird passed the pipe
                if (pipe.getX() + pipe.getWidth() < 50 && pipe.getX() + pipe.getWidth() > 0) {
                    scoreBoard.updateScore();
                }
            }
            
            // For demo purposes, simulate game loop delay
            try {
                Thread.sleep(16); // ~60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}