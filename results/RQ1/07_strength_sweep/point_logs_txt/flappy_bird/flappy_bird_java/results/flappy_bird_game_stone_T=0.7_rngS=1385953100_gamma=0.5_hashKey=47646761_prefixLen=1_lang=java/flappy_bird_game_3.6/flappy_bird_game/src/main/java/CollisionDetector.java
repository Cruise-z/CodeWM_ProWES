/**
 * Detects collisions between game objects in the Flappy Bird game.
 * Implements pure rule logic for collision checking.
 */
public class CollisionDetector {
    
    /** Default screen height for boundary checking */
    private static final int DEFAULT_SCREEN_HEIGHT = 600;
    
    /** Default screen width for boundary checking */
    private static final int DEFAULT_SCREEN_WIDTH = 400;
    
    /** Screen height for boundary checking */
    private final int screenHeight;
    
    /** Screen width for boundary checking */
    private final int screenWidth;
    
    /**
     * Constructs a new CollisionDetector with default screen dimensions.
     */
    public CollisionDetector() {
        this(DEFAULT_SCREEN_HEIGHT, DEFAULT_SCREEN_WIDTH);
    }
    
    /**
     * Constructs a new CollisionDetector with specified screen dimensions.
     *
     * @param screenHeight Height of the screen
     * @param screenWidth Width of the screen
     */
    public CollisionDetector(int screenHeight, int screenWidth) {
        this.screenHeight = screenHeight;
        this.screenWidth = screenWidth;
    }
    
    /**
     * Detects if the bird has collided with a pipe.
     *
     * @param bird Bird object to check
     * @param pipe Pipe object to check
     * @return true if collision detected, false otherwise
     */
    public boolean detectPipeCollision(Bird bird, Pipe pipe) {
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int birdRadius = 10; // Assuming bird radius for collision detection
        
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getPipeWidth();
        
        // Check if bird is within pipe's horizontal range
        if (birdX + birdRadius > pipeX && birdX - birdRadius < pipeX + pipeWidth) {
            // Check if bird is above top pipe or below bottom pipe
            int topPipeHeight = pipe.getTopPipeHeight();
            int topPipeY = pipe.getTopPipeY();
            int bottomPipeY = pipe.getBottomPipeY();
            int bottomPipeHeight = pipe.getBottomPipeHeight();
            
            // Bird hits top pipe
            if (birdY - birdRadius < topPipeHeight + topPipeY) {
                return true;
            }
            
            // Bird hits bottom pipe
            if (birdY + birdRadius > bottomPipeY) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Detects if the bird has collided with the ground or ceiling.
     *
     * @param bird Bird object to check
     * @return true if collision with boundaries detected, false otherwise
     */
    public boolean detectBoundaryCollision(Bird bird) {
        int birdY = bird.getYPosition();
        int birdRadius = 10; // Assuming bird radius for collision detection
        
        // Bird hits the ground
        if (birdY + birdRadius > screenHeight) {
            return true;
        }
        
        // Bird hits the ceiling
        if (birdY - birdRadius < 0) {
            return true;
        }
        
        return false;
    }
}