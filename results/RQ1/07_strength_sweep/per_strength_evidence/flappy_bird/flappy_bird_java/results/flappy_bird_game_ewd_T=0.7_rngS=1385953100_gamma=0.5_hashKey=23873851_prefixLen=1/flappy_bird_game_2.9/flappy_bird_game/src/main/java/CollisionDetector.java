/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default height of the game screen */
    private static final int DEFAULT_SCREEN_HEIGHT = 400;
    /** Default width of the game screen */
    private static final int DEFAULT_SCREEN_WIDTH = 400;
    
    /** Height of the game screen */
    private final int screenHeight;
    /** Width of the game screen */
    private final int screenWidth;
    
    /**
     * Constructor for CollisionDetector class.
     * Initializes the detector with default screen dimensions.
     */
    public CollisionDetector() {
        this.screenHeight = DEFAULT_SCREEN_HEIGHT;
        this.screenWidth = DEFAULT_SCREEN_WIDTH;
    }
    
    /**
     * Constructor for CollisionDetector class with custom screen dimensions.
     *
     * @param screenHeight height of the game screen
     * @param screenWidth width of the game screen
     */
    public CollisionDetector(int screenHeight, int screenWidth) {
        this.screenHeight = screenHeight;
        this.screenWidth = screenWidth;
    }
    
    /**
     * Detects if there is a collision between the bird and a pipe.
     *
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Check if bird hits the ground or ceiling
        if (bird.getYPosition() <= 0 || bird.getYPosition() >= screenHeight) {
            return true;
        }
        
        // Get bird position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int birdWidth = 30;  // Assuming bird width is 30 pixels
        int birdHeight = 30; // Assuming bird height is 30 pixels
        
        // Get pipe position and dimensions
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getPipeWidth();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Check collision with top pipe
        if (birdX + birdWidth > pipeX && 
            birdX < pipeX + pipeWidth && 
            birdY < topPipeHeight) {
            return true;
        }
        
        // Check collision with bottom pipe
        if (birdX + birdWidth > pipeX && 
            birdX < pipeX + pipeWidth && 
            birdY + birdHeight > screenHeight - bottomPipeHeight) {
            return true;
        }
        
        return false;
    }
}