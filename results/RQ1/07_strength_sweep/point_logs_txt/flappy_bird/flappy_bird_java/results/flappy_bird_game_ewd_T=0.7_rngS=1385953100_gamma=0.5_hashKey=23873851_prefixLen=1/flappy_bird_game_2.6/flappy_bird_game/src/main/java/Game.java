/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** Default game width */
    private static final int DEFAULT_GAME_WIDTH = 400;
    /** Default game height */
    private static final int DEFAULT_GAME_HEIGHT = 600;
    /** Default maximum number of pipes to manage */
    private static final int MAX_PIPES = 5;

    /** The bird in the game */
    private Bird bird;
    /** Array of pipes in the game */
    private Pipe[] pipes;
    /** Collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    /** Score board for tracking the player's score */
    private ScoreBoard scoreBoard;

    /**
     * Constructor initializes the game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new Pipe[MAX_PIPES];
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize pipes array
        for (int i = 0; i < MAX_PIPES; i++) {
            pipes[i] = new Pipe();
        }
    }

    /**
     * Starts the game loop.
     * This method runs the main game logic including movement, collision detection, and scoring.
     */
    public void startGame() {
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate a basic game step
        
        // Move the bird
        bird.move();
        
        // Move pipes and generate new ones
        for (Pipe pipe : pipes) {
            pipe.move();
            
            // Generate new pipe when current one goes off screen
            if (pipe.isOffScreen()) {
                pipe.generate();
                pipe.x = DEFAULT_GAME_WIDTH;
            }
        }
        
        // Check for collisions
        if (collisionDetector.detectCollision(bird, pipes)) {
            // Handle collision (in a real game, this might end the game)
            System.out.println("Collision detected!");
        }
        
        // Check if bird passed any pipes and update score
        for (Pipe pipe : pipes) {
            if (pipe.checkPassed(bird.getX())) {
                scoreBoard.updateScore();
            }
        }
    }

    /**
     * Makes the bird flap.
     * This is typically called when the player interacts with the game (e.g., presses spacebar).
     */
    public void flap() {
        bird.flap();
    }

    /**
     * Gets the current score.
     *
     * @return The current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }

    /**
     * Gets the bird object.
     *
     * @return The bird object
     */
    public Bird getBird() {
        return bird;
    }

    /**
     * Gets the pipes array.
     *
     * @return The pipes array
     */
    public Pipe[] getPipes() {
        return pipes;
    }

    /**
     * Gets the score board.
     *
     * @return The score board
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
}