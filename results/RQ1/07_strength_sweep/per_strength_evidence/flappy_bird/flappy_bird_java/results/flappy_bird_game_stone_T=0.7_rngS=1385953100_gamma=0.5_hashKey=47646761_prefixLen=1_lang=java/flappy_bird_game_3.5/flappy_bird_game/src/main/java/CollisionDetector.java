/**
 * Detects collisions between game objects in the Flappy Bird game.
 * Implements pure collision checking rules without side effects.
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
     * @param screenHeight Height of the game screen
     * @param screenWidth Width of the game screen
     */
    public CollisionDetector(int screenHeight, int screenWidth) {
        this.screenHeight = screenHeight;
        this.screenWidth = screenWidth;
    }
    
    /**
     * Detects if the bird has collided with pipes or boundaries.
     *
     * @param bird Bird object to check for collisions
     * @param pipes List of pipes to check against
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes) {
        // Check boundary collisions
        if (detectBoundaryCollision(bird)) {
            return true;
        }
        
        // Check pipe collisions
        for (Pipe pipe : pipes) {
            if (detectPipeCollision(bird, pipe)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Checks if the bird has hit the screen boundaries.
     *
     * @param bird Bird object to check
     * @return true if bird hits boundary, false otherwise
     */
    private boolean detectBoundaryCollision(Bird bird) {
        int yPosition = bird.getYPosition();
        int xPosition = bird.getXPosition();
        
        // Bird hits ground or ceiling
        return yPosition <= 0 || yPosition >= screenHeight;
    }
    
    /**
     * Checks if the bird has collided with a pipe.
     *
     * @param bird Bird object to check
     * @param pipe Pipe object to check against
     * @return true if collision detected, false otherwise
     */
    private boolean detectPipeCollision(Bird bird, Pipe pipe) {
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int birdRadius = 10; // Assuming bird radius for collision detection
        
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getPipeWidth();
        
        // Simple rectangle collision detection
        // Check if bird's x position is within pipe's x range
        if (birdX + birdRadius > pipeX && birdX - birdRadius < pipeX + pipeWidth) {
            // Check if bird's y position is within pipe's gap
            int topPipeHeight = pipe.getTopPipeHeight();
            int bottomPipeY = pipe.getBottomPipeY();
            
            // Bird hits top pipe or bottom pipe
            return birdY - birdRadius < topPipeHeight || birdY + birdRadius > bottomPipeY;
        }
        
        return false;
    }
}