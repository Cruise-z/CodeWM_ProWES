/**
 * Detects collisions between the bird and pipes or ground/ceiling in the Flappy Bird game.
 * This class contains pure rule implementations for collision detection.
 */
public class CollisionDetector {
    
    /** Default height of the game window */
    private static final int DEFAULT_WINDOW_HEIGHT = 600;
    /** Default width of the game window */
    private static final int DEFAULT_WINDOW_WIDTH = 400;
    /** Default ground level position */
    private static final int GROUND_LEVEL = 550;
    /** Default ceiling level position */
    private static final int CEILING_LEVEL = 0;
    
    /** Height of the game window */
    private int windowHeight;
    /** Width of the game window */
    private int windowWidth;
    /** Ground level position */
    private int groundLevel;
    /** Ceiling level position */
    private int ceilingLevel;
    
    /**
     * Constructs a new CollisionDetector with default window dimensions.
     */
    public CollisionDetector() {
        this.windowHeight = DEFAULT_WINDOW_HEIGHT;
        this.windowWidth = DEFAULT_WINDOW_WIDTH;
        this.groundLevel = GROUND_LEVEL;
        this.ceilingLevel = CEILING_LEVEL;
    }
    
    /**
     * Constructs a new CollisionDetector with specified window dimensions.
     *
     * @param windowHeight the height of the game window
     * @param windowWidth the width of the game window
     * @param groundLevel the ground level position
     * @param ceilingLevel the ceiling level position
     */
    public CollisionDetector(int windowHeight, int windowWidth, int groundLevel, int ceilingLevel) {
        this.windowHeight = windowHeight;
        this.windowWidth = windowWidth;
        this.groundLevel = groundLevel;
        this.ceilingLevel = ceilingLevel;
    }
    
    /**
     * Detects if the bird has collided with any pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectPipeCollision(Bird bird, Pipe pipe) {
        // Get bird position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int birdWidth = 30;  // Assuming bird width is 30 pixels
        int birdHeight = 30; // Assuming bird height is 30 pixels
        
        // Get pipe position and dimensions
        int pipeX = pipe.getXPosition();
        int pipeTopHeight = pipe.getTopPipeHeight();
        int pipeBottomHeight = pipe.getBottomPipeHeight();
        int pipeWidth = 50;
        int gapSize = pipe.getGapSize();
        
        // Check collision with top pipe
        boolean topPipeCollision = (
            birdX + birdWidth > pipeX &&
            birdX < pipeX + pipeWidth &&
            birdY < pipeTopHeight
        );
        
        // Check collision with bottom pipe
        boolean bottomPipeCollision = (
            birdX + birdWidth > pipeX &&
            birdX < pipeX + pipeWidth &&
            birdY + birdHeight > windowHeight - pipeBottomHeight
        );
        
        return topPipeCollision || bottomPipeCollision;
    }
    
    /**
     * Detects if the bird has collided with the ground.
     * 
     * @param bird the bird object
     * @return true if collision detected, false otherwise
     */
    public boolean detectGroundCollision(Bird bird) {
        int birdY = bird.getYPosition();
        int birdHeight = 30; // Assuming bird height is 30 pixels
        
        return birdY + birdHeight >= groundLevel;
    }
    
    /**
     * Detects if the bird has collided with the ceiling.
     * 
     * @param bird the bird object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCeilingCollision(Bird bird) {
        int birdY = bird.getYPosition();
        
        return birdY <= ceilingLevel;
    }
    
    /**
     * Detects if the bird has collided with anything (pipes, ground, or ceiling).
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if any collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        return detectPipeCollision(bird, pipe) || 
               detectGroundCollision(bird) || 
               detectCeilingCollision(bird);
    }
}