/**
 * Game orchestrates the core game logic for Flappy Bird.
 * This class manages the game state, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The list of pipes currently in the game */
    private java.util.List<Pipe> pipes;
    
    /** Collision detector for checking game collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** The ground level for collision detection */
    private static final double GROUND_LEVEL = 500.0;
    
    /** The ceiling level for collision detection */
    private static final double CEILING_LEVEL = 0.0;
    
    /** The initial x position for pipes */
    private static final double INITIAL_PIPE_X = 400.0;
    
    /** The interval at which new pipes are generated */
    private static final int PIPE_GENERATION_INTERVAL = 150;

    /**
     * Constructs a new Game object and initializes all game components.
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
     * Starts the game loop and manages game state updates.
     * This method runs the core game logic including bird movement,
     * pipe movement, collision detection, and score updates.
     */
    public void startGame() {
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate a single frame update
        
        // Move the bird
        bird.move();
        
        // Move pipes and generate new ones
        for (Pipe pipe : pipes) {
            pipe.move();
        }
        
        // Generate new pipes periodically
        if (pipes.size() == 0 || pipes.get(pipes.size() - 1).getXPosition() < INITIAL_PIPE_X - PIPE_GENERATION_INTERVAL) {
            pipes.add(new Pipe(INITIAL_PIPE_X));
        }
        
        // Remove pipes that are off screen
        pipes.removeIf(Pipe::isOffScreen);
        
        // Check for collisions
        boolean groundCollision = collisionDetector.checkGroundCollision(bird, GROUND_LEVEL);
        boolean ceilingCollision = collisionDetector.checkCeilingCollision(bird, CEILING_LEVEL);
        boolean pipeCollision = collisionDetector.checkPipeCollision(bird, pipes);
        
        // Update score if bird passes through a pipe
        // This is a simplified implementation - in a real game, you'd track which pipes have been passed
        if (!pipes.isEmpty() && bird.getYPosition() > pipes.get(0).getTopPipeHeight() && 
            bird.getYPosition() + bird.getHeight() < pipes.get(0).getBottomPipeYPosition()) {
            scoreBoard.updateScore();
        }
        
        // Handle collisions (in a real game, this would end the game)
        if (groundCollision || ceilingCollision || pipeCollision) {
            // Game over logic would go here
        }
    }
}