/**
 * CollisionDetector class handles collision detection logic for the Flappy Bird game.
 * It checks for collisions between the bird and pipes, as well as bird and ground/celling.
 */
public class CollisionDetector {
    
    /** Default height of the game window */
    private static final int DEFAULT_WINDOW_HEIGHT = 400;
    
    /** Default width of the game window */
    private static final int DEFAULT_WINDOW_WIDTH = 400;
    
    /** Default ground level position */
    private static final int DEFAULT_GROUND_LEVEL = 380;
    
    /** Game window height */
    private int windowHeight;
    
    /** Game window width */
    private int windowWidth;
    
    /** Ground level position */
    private int groundLevel;

    /**
     * Constructor for CollisionDetector class.
     * Initializes the collision detector with default values.
     */
    public CollisionDetector() {
        this.windowHeight = DEFAULT_WINDOW_HEIGHT;
        this.windowWidth = DEFAULT_WINDOW_WIDTH;
        this.groundLevel = DEFAULT_GROUND_LEVEL;
    }

    /**
     * Detects if there is a collision between the bird and pipes or ground/celling.
     * 
     * @param bird The bird object to check collision for
     * @param pipe The pipe object to check collision with
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe's position and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gapSize = pipe.getGapSize();
        
        // Check if bird hits the ground or ceiling
        if (birdY <= 0 || birdY >= groundLevel) {
            return true;
        }
        
        // Check if bird hits the pipe
        // Bird is within pipe's horizontal range
        if (birdX + 30 > pipeX && birdX < pipeX + 50) {
            // Bird hits top pipe
            if (birdY < topPipeHeight) {
                return true;
            }
            // Bird hits bottom pipe
            if (birdY + 30 > topPipeHeight + gapSize) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Set the game window height.
     * 
     * @param windowHeight The new game window height
     */
    public void setWindowHeight(int windowHeight) {
        this.windowHeight = windowHeight;
    }
    
    /**
     * Set the game window width.
     * 
     * @param windowWidth The new game window width
     */
    public void setWindowWidth(int windowWidth) {
        this.windowWidth = windowWidth;
    }
    
    /**
     * Set the ground level position.
     * 
     * @param groundLevel The new ground level position
     */
    public void setGroundLevel(int groundLevel) {
        this.groundLevel = groundLevel;
    }
}