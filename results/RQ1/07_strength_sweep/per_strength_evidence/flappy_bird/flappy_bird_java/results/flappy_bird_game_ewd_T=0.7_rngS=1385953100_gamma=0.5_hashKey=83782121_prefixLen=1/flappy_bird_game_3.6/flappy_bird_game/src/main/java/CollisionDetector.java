/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision rules without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default width of the bird for collision detection */
    private static final int DEFAULT_BIRD_WIDTH = 34;
    
    /** Default height of the bird for collision detection */
    private static final int DEFAULT_BIRD_HEIGHT = 24;
    
    /** Default width of the pipe for collision detection */
    private static final int DEFAULT_PIPE_WIDTH = 50;
    
    /** Default gap size between pipes for collision detection */
    private static final int DEFAULT_GAP_SIZE = 150;

    /**
     * Checks if the bird has collided with any pipe.
     *
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe's position and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeY = pipe.getTopPipeY();
        int bottomPipeY = pipe.getBottomPipeY();
        int pipeWidth = pipe.getPipeWidth();
        
        // Define bird's hitbox boundaries
        int birdLeft = birdX;
        int birdRight = birdX + DEFAULT_BIRD_WIDTH;
        int birdTop = birdY;
        int birdBottom = birdY + DEFAULT_BIRD_HEIGHT;
        
        // Define top pipe boundaries
        int topPipeLeft = pipeX;
        int topPipeRight = pipeX + pipeWidth;
        int topPipeTop = 0;
        int topPipeBottom = topPipeY;
        
        // Define bottom pipe boundaries
        int bottomPipeLeft = pipeX;
        int bottomPipeRight = pipeX + pipeWidth;
        int bottomPipeTop = bottomPipeY;
        int bottomPipeBottom = 600; // Assuming game height is 600
        
        // Check collision with top pipe
        boolean topPipeCollision = 
            birdRight > topPipeLeft && 
            birdLeft < topPipeRight && 
            birdBottom > topPipeTop && 
            birdTop < topPipeBottom;
            
        // Check collision with bottom pipe
        boolean bottomPipeCollision = 
            birdRight > bottomPipeLeft && 
            birdLeft < bottomPipeRight && 
            birdBottom > bottomPipeTop && 
            birdTop < bottomPipeBottom;
            
        return topPipeCollision || bottomPipeCollision;
    }
}