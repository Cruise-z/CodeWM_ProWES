/**
 * Detects collisions between the bird and pipes or ground/ceiling.
 * Implements pure collision detection rules without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default height of the game window */
    private static final int DEFAULT_WINDOW_HEIGHT = 600;
    
    /** Default width of the game window */
    private static final int DEFAULT_WINDOW_WIDTH = 400;
    
    /** Default ceiling height (top of the screen) */
    private static final int DEFAULT_CEILING_HEIGHT = 0;
    
    /** Default ground height (bottom of the screen) */
    private static final int DEFAULT_GROUND_HEIGHT = 600;
    
    /** Game window height */
    private final int windowHeight;
    
    /** Game window width */
    private final int windowWidth;
    
    /** Ceiling height */
    private final int ceilingHeight;
    
    /** Ground height */
    private final int groundHeight;
    
    /**
     * Constructor for CollisionDetector class.
     * Initializes the collision detector with default game window dimensions.
     */
    public CollisionDetector() {
        this.windowHeight = DEFAULT_WINDOW_HEIGHT;
        this.windowWidth = DEFAULT_WINDOW_WIDTH;
        this.ceilingHeight = DEFAULT_CEILING_HEIGHT;
        this.groundHeight = DEFAULT_GROUND_HEIGHT;
    }
    
    /**
     * Constructor for CollisionDetector class with custom dimensions.
     * 
     * @param windowHeight the height of the game window
     * @param windowWidth the width of the game window
     * @param ceilingHeight the height of the ceiling
     * @param groundHeight the height of the ground
     */
    public CollisionDetector(int windowHeight, int windowWidth, int ceilingHeight, int groundHeight) {
        this.windowHeight = windowHeight;
        this.windowWidth = windowWidth;
        this.ceilingHeight = ceilingHeight;
        this.groundHeight = groundHeight;
    }
    
    /**
     * Detects if there is a collision between the bird and pipes or ground/ceiling.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Check collision with ceiling
        if (bird.getYPosition() <= ceilingHeight) {
            return true;
        }
        
        // Check collision with ground
        if (bird.getYPosition() >= groundHeight - 50) { // Assuming bird height is about 50 pixels
            return true;
        }
        
        // Check collision with pipes
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int pipeX = pipe.getXPosition();
        
        // Simple bounding box collision detection
        // Bird is roughly 30x30 pixels, pipe is 50 pixels wide
        if (birdX + 30 > pipeX && birdX < pipeX + 50) {
            // Check if bird is above top pipe or below bottom pipe
            int topPipeBottom = pipe.getTopPipeHeight();
            int bottomPipeTop = topPipeBottom + pipe.getGapSize();
            
            if (birdY < topPipeBottom || birdY + 30 > bottomPipeTop) {
                return true;
            }
        }
        
        return false;
    }
}