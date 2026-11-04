/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including initialization, updating game state,
 * checking for collisions, and managing the score.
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
    
    /** The game screen width */
    private static final int SCREEN_WIDTH = 400;
    
    /** The game screen height */
    private static final int SCREEN_HEIGHT = 400;
    
    /** The ground level y-coordinate */
    private static final double GROUND_Y = SCREEN_HEIGHT;
    
    /** The ceiling level y-coordinate */
    private static final double CEILING_Y = 0;
    
    /** The interval between pipe generations in game ticks */
    private static final int PIPE_GENERATION_INTERVAL = 100;
    
    /** The current game tick count */
    private int tickCount;

    /**
     * Creates a new game instance with initialized components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.tickCount = 0;
    }

    /**
     * Starts the game loop and initializes the game state.
     */
    public void startGame() {
        // Initialize the first pipe
        pipes.add(Pipe.generate(SCREEN_WIDTH));
        
        // Game loop simulation
        while (true) {
            updateGameState();
            
            // Break condition for demonstration purposes
            // In a real implementation, this would be replaced with actual game end conditions
            if (tickCount > 1000) {
                break;
            }
            
            tickCount++;
        }
    }

    /**
     * Updates the game state including bird movement, pipe movement, collision detection,
     * and score updates.
     */
    private void updateGameState() {
        // Move the bird
        bird.move();
        
        // Move all pipes
        for (Pipe pipe : pipes) {
            pipe.move();
        }
        
        // Generate new pipes periodically
        if (tickCount % PIPE_GENERATION_INTERVAL == 0) {
            pipes.add(Pipe.generate(SCREEN_WIDTH));
        }
        
        // Remove pipes that have moved off screen
        pipes.removeIf(pipe -> pipe.isOffScreen(SCREEN_WIDTH));
        
        // Check for collisions
        checkCollisions();
        
        // Update score based on passed pipes
        updateScore();
    }

    /**
     * Checks for collisions between the bird and game elements.
     */
    private void checkCollisions() {
        // Check ground collision
        if (collisionDetector.checkGroundCollision(bird, GROUND_Y)) {
            // Handle game over logic here
            System.out.println("Game Over: Bird hit the ground!");
            return;
        }
        
        // Check ceiling collision
        if (collisionDetector.checkCeilingCollision(bird, CEILING_Y)) {
            // Handle game over logic here
            System.out.println("Game Over: Bird hit the ceiling!");
            return;
        }
        
        // Check pipe collisions
        for (Pipe pipe : pipes) {
            if (collisionDetector.checkPipeCollision(bird, pipe)) {
                // Handle game over logic here
                System.out.println("Game Over: Bird hit a pipe!");
                return;
            }
        }
    }

    /**
     * Updates the score based on the bird passing pipes.
     */
    private void updateScore() {
        for (Pipe pipe : pipes) {
            if (collisionDetector.checkPassPipe(bird, pipe)) {
                scoreBoard.updateScore(1);
                System.out.println("Score: " + scoreBoard.getScore());
            }
        }
    }

    /**
     * Gets the current bird in the game.
     *
     * @return the bird
     */
    public Bird getBird() {
        return bird;
    }

    /**
     * Gets the list of pipes in the game.
     *
     * @return the list of pipes
     */
    public java.util.List<Pipe> getPipes() {
        return pipes;
    }

    /**
     * Gets the collision detector used in the game.
     *
     * @return the collision detector
     */
    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
    }

    /**
     * Gets the scoreboard for the game.
     *
     * @return the scoreboard
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
}