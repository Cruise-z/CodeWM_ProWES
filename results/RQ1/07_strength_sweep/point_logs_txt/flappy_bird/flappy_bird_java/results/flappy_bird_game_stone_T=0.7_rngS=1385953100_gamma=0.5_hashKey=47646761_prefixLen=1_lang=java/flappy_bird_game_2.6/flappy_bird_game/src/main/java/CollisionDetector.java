/**
 * Detects collisions between game objects in the Flappy Bird game.
 * Implements pure collision detection rules without side effects.
 */
public class CollisionDetector {
    
    /** Default height of the game window */
    private static final int DEFAULT_WINDOW_HEIGHT = 600;
    
    /** Default width of the game window */
    private static final int DEFAULT_WINDOW_WIDTH = 400;
    
    /** Height of the game window */
    private final int windowHeight;
    
    /** Width of the game window */
    private final int windowWidth;
    
    /**
     * Constructs a new CollisionDetector with default window dimensions.
     */
    public CollisionDetector() {
        this(DEFAULT_WINDOW_HEIGHT, DEFAULT_WINDOW_WIDTH);
    }
    
    /**
     * Constructs a new CollisionDetector with specified window dimensions.
     *
     * @param windowHeight Height of the game window
     * @param windowWidth Width of the game window
     */
    public CollisionDetector(int windowHeight, int windowWidth) {
        this.windowHeight = windowHeight;
        this.windowWidth = windowWidth;
    }
    
    /**
     * Detects if the bird has collided with a pipe.
     *
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int birdRadius = 10; // Assuming bird radius for collision detection
        
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getPipeWidth();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gapSize = pipe.getGapSize();
        
        // Check collision with top pipe
        if (birdX + birdRadius > pipeX && 
            birdX - birdRadius < pipeX + pipeWidth &&
            birdY - birdRadius < topPipeHeight) {
            return true;
        }
        
        // Check collision with bottom pipe
        if (birdX + birdRadius > pipeX && 
            birdX - birdRadius < pipeX + pipeWidth &&
            birdY + birdRadius > windowHeight - bottomPipeHeight) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Detects if the bird has hit the ground or ceiling.
     *
     * @param bird The bird object
     * @return true if bird hits ground or ceiling, false otherwise
     */
    public boolean detectBoundaryCollision(Bird bird) {
        int birdY = bird.getYPosition();
        int birdRadius = 10; // Assuming bird radius for boundary detection
        
        // Check if bird hits the ground
        if (birdY + birdRadius > windowHeight) {
            return true;
        }
        
        // Check if bird hits the ceiling
        if (birdY - birdRadius < 0) {
            return true;
        }
        
        return false;
    }
}