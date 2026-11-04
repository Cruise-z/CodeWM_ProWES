/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default height of the game screen */
    private static final int SCREEN_HEIGHT = 400;
    
    /** Default width of the game screen */
    private static final int SCREEN_WIDTH = 400;
    
    /** Default radius of the bird (approximate for collision detection) */
    private static final int BIRD_RADIUS = 15;
    
    /**
     * Detects if the bird has collided with any pipe or the ground/floor.
     * 
     * @param bird The bird object to check for collisions
     * @param pipe The pipe object to check for collisions
     * @return true if a collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position and pipe dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int pipeWidth = pipe.getPipeWidth();
        
        // Check collision with top pipe
        if (birdX + BIRD_RADIUS > pipeX && 
            birdX - BIRD_RADIUS < pipeX + pipeWidth &&
            birdY - BIRD_RADIUS < topPipeHeight) {
            return true;
        }
        
        // Check collision with bottom pipe
        if (birdX + BIRD_RADIUS > pipeX && 
            birdX - BIRD_RADIUS < pipeX + pipeWidth &&
            birdY + BIRD_RADIUS > 400 - bottomPipeHeight) {
            return true;
        }
        
        // Check collision with ground
        if (birdY + BIRD_RADIUS > SCREEN_HEIGHT) {
            return true;
        }
        
        // Check collision with ceiling
        if (birdY - BIRD_RADIUS < 0) {
            return true;
        }
        
        return false;
    }
}