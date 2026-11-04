/**
 * Game class orchestrates the core game logic for Flappy Bird.
 * This class manages the game state, including the bird, pipes, collision detection,
 * and score tracking.
 */
public class Game {
    /** The bird in the game. */
    private Bird bird;
    
    /** The list of pipes in the game. */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score. */
    private ScoreBoard scoreBoard;
    
    /** The current game state. */
    private boolean isRunning;
    
    /** The initial x position for generating new pipes. */
    private static final double PIPE_SPAWN_X = 400.0;
    
    /** The interval between pipe generations in frames. */
    private static final int PIPE_GENERATION_INTERVAL = 100;

    /**
     * Constructs a new Game object and initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }

    /**
     * Starts the game loop.
     * This method initializes the game state and begins the main game loop.
     */
    public void startGame() {
        isRunning = true;
        int frameCount = 0;
        
        // Initialize with one pipe
        pipes.add(new Pipe(PIPE_SPAWN_X));
        
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes periodically
            if (frameCount % PIPE_GENERATION_INTERVAL == 0) {
                pipes.add(new Pipe(PIPE_SPAWN_X));
            }
            
            // Remove pipes that have moved off screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                isRunning = false;
                break;
            }
            
            // Update score for passed pipes
            updateScoreForPassedPipes();
            
            // Simulate game loop delay (for demonstration purposes)
            try {
                Thread.sleep(16); // ~60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
            
            frameCount++;
        }
    }
    
    /**
     * Updates the score for pipes that have been passed by the bird.
     * This method checks each pipe to see if it has been passed and increments
     * the score accordingly.
     */
    private void updateScoreForPassedPipes() {
        for (Pipe pipe : pipes) {
            // Check if bird has passed this pipe (simplified check)
            if (pipe.getXPosition() + Pipe.getPipeWidth() < 50) {
                scoreBoard.updateScore();
            }
        }
    }
}