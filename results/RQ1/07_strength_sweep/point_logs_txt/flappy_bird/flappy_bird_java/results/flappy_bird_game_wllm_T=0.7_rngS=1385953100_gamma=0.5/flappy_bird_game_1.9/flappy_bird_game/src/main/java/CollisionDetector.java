/**
 * CollisionDetector class handles the detection of collisions between the bird and pipes.
 * It implements pure rule logic for determining game over conditions.
 */
public class CollisionDetector {
    
    /** Default height of the game window */
    private static final int DEFAULT_WINDOW_HEIGHT = 600;
    
    /** Default width of the game window */
    private static final int DEFAULT_WINDOW_WIDTH = 400;
    
    /** Default border size for game boundaries */
    private static final int DEFAULT_BORDER_SIZE = 10;
    
    /** Height of the game window */
    private int windowHeight;
    
    /** Width of the game window */
    private int windowWidth;
    
    /** Size of the game borders */
    private int borderSize;
    
    /**
     * Constructor initializes the collision detector with default window dimensions.
     */
    public CollisionDetector() {
        this.windowHeight = DEFAULT_WINDOW_HEIGHT;
        this.windowWidth = DEFAULT_WINDOW_WIDTH;
        this.borderSize = DEFAULT_BORDER_SIZE;
    }
    
    /**
     * Detects if there is a collision between the bird and pipes or game boundaries.
     * 
     * @param bird The bird object to check for collisions
     * @param pipe The pipe object to check for collisions
     * @return true if collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Check collision with top pipe
        if (isCollidingWithTopPipe(bird, pipe)) {
            return true;
        }
        
        // Check collision with bottom pipe
        if (isCollidingWithBottomPipe(bird, pipe)) {
            return true;
        }
        
        // Check collision with ground
        if (bird.getYPosition() + 20 >= windowHeight - borderSize) {
            return true;
        }
        
        // Check collision with ceiling
        if (bird.getYPosition() <= borderSize) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Checks if the bird collides with the top pipe.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision occurred, false otherwise
     */
    private boolean isCollidingWithTopPipe(Bird bird, Pipe pipe) {
        // Check if bird's x position is within the pipe's x range
        if (bird.getXPosition() + 20 > pipe.getXPosition() && 
            bird.getXPosition() < pipe.getXPosition() + pipe.getPipeWidth()) {
            
            // Check if bird's y position is above the bottom of the top pipe
            if (bird.getYPosition() < pipe.getTopPipeY()) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Checks if the bird collides with the bottom pipe.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision occurred, false otherwise
     */
    private boolean isCollidingWithBottomPipe(Bird bird, Pipe pipe) {
        // Check if bird's x position is within the pipe's x range
        if (bird.getXPosition() + 20 > pipe.getXPosition() && 
            bird.getXPosition() < pipe.getXPosition() + pipe.getPipeWidth()) {
            
            // Check if bird's y position is below the top of the bottom pipe
            if (bird.getYPosition() + 20 > pipe.getBottomPipeY()) {
                return true;
            }
        }
        return false;
    }
}