/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default width of the bird */
    private static final int BIRD_WIDTH = 34;
    /** Default height of the bird */
    private static final int BIRD_HEIGHT = 24;
    
    /**
     * Detects if there is a collision between the bird and a pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe position and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int pipeWidth = pipe.getWidth();
        
        // Define bird hitbox
        int birdLeft = birdX;
        int birdRight = birdX + BIRD_WIDTH;
        int birdTop = birdY;
        int birdBottom = birdY + BIRD_HEIGHT;
        
        // Define top pipe hitbox
        int topPipeLeft = pipeX;
        int topPipeRight = pipeX + pipeWidth;
        int topPipeTop = 0;
        int topPipeBottom = topPipeHeight;
        
        // Define bottom pipe hitbox
        int bottomPipeLeft = pipeX;
        int bottomPipeRight = pipeX + pipeWidth;
        int bottomPipeTop = 600 - bottomPipeHeight;
        int bottomPipeBottom = 600;
        
        // Check collision with top pipe
        boolean topPipeCollision = birdRight > topPipeLeft && 
                                   birdLeft < topPipeRight && 
                                   birdBottom > topPipeTop && 
                                   birdTop < topPipeBottom;
        
        // Check collision with bottom pipe
        boolean bottomPipeCollision = birdRight > bottomPipeLeft && 
                                      birdLeft < bottomPipeRight && 
                                      birdBottom > bottomPipeTop && 
                                      birdTop < bottomPipeBottom;
        
        // Return true if either pipe has collided
        return topPipeCollision || bottomPipeCollision;
    }
}