/**
 * Game orchestrates the core game logic for Flappy Bird.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The list of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking game collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** The game state indicating if the game is running */
    private boolean isRunning;
    
    /** The game width */
    private static final int GAME_WIDTH = 400;
    
    /** The game height */
    private static final int GAME_HEIGHT = 400;
    
    /** The pipe spacing for generating new pipes */
    private static final int PIPE_SPACING = 200;
    
    /** The initial x position for pipes */
    private static final double INITIAL_PIPE_X = GAME_WIDTH;

    /**
     * Creates a new game instance with default settings.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }

    /**
     * Starts the game loop and initializes game state.
     */
    public void startGame() {
        isRunning = true;
        // Initialize the first pipe
        pipes.add(new Pipe(INITIAL_PIPE_X));
        
        // Main game loop simulation
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes as needed
            if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < INITIAL_PIPE_X - PIPE_SPACING) {
                pipes.add(new Pipe(INITIAL_PIPE_X));
            }
            
            // Remove off-screen pipes
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.detectBoundaryCollision(bird) || 
                collisionDetector.detectPipeCollision(bird, pipes.get(0))) {
                isRunning = false;
                break;
            }
            
            // Update score when passing pipes
            // For simplicity, we'll just check if the bird passed the first pipe
            // In a real implementation, this would need more sophisticated logic
            if (!pipes.isEmpty() && pipes.get(0).getX() + pipes.get(0).getWidth() < 50) {
                scoreBoard.updateScore();
            }
            
            // Small delay to simulate game loop timing
            try {
                Thread.sleep(16); // Approximately 60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Makes the bird flap upward.
     */
    public void flap() {
        bird.flap();
    }

    /**
     * Gets the current score of the game.
     *
     * @return the current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }

    /**
     * Gets the bird entity.
     *
     * @return the bird
     */
    public Bird getBird() {
        return bird;
    }

    /**
     * Gets the list of pipes.
     *
     * @return the list of pipes
     */
    public java.util.List<Pipe> getPipes() {
        return pipes;
    }

    /**
     * Gets the collision detector.
     *
     * @return the collision detector
     */
    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
    }

    /**
     * Gets the scoreboard.
     *
     * @return the scoreboard
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
}