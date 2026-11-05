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
    
    /** The game state indicating if the game is running */
    private boolean isRunning;
    
    /** The initial x-position of the bird */
    private static final int BIRD_X_POSITION = 100;
    
    /** The game height */
    private static final int GAME_HEIGHT = 600;
    
    /** The interval at which new pipes are generated */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** Counter for pipe generation */
    private int pipeGenerationCounter;
    
    /**
     * Constructor for Game class.
     * Initializes game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
        this.pipeGenerationCounter = 0;
    }
    
    /**
     * Starts the game loop.
     * Initializes the game state and begins the game cycle.
     */
    public void startGame() {
        this.isRunning = true;
        this.pipeGenerationCounter = 0;
        
        // Initialize with one pipe
        pipes.add(new Pipe());
        
        // Game loop
        while (isRunning) {
            // Move bird
            bird.move();
            
            // Move pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes
            pipeGenerationCounter++;
            if (pipeGenerationCounter >= PIPE_GENERATION_INTERVAL) {
                pipes.add(new Pipe());
                pipeGenerationCounter = 0;
            }
            
            // Remove off-screen pipes
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                isRunning = false;
                break;
            }
            
            // Update score for passed pipes
            updateScoreForPassedPipes();
            
            // Simulate game speed
            try {
                Thread.sleep(20); // Sleep for about 20ms to control game speed
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the score when the bird passes a pipe.
     * Checks each pipe to see if it has been passed and updates the score accordingly.
     */
    private void updateScoreForPassedPipes() {
        for (Pipe pipe : pipes) {
            // Check if bird has passed the pipe
            if (!pipe.getPassedBird() && pipe.getXPosition() + pipe.getWidth() < BIRD_X_POSITION) {
                pipe.setPassedBird();
                scoreBoard.updateScore();
            }
        }
    }
    
    /**
     * Makes the bird flap upward.
     * This method is called when the player triggers the flap action.
     */
    public void flap() {
        bird.flap();
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Gets the bird's current y-position.
     *
     * @return the bird's y-position
     */
    public double getBirdYPosition() {
        return bird.getYPosition();
    }
    
    /**
     * Gets the list of pipes.
     *
     * @return the list of pipes
     */
    public java.util.List<Pipe> getPipes() {
        return pipes;
    }
}