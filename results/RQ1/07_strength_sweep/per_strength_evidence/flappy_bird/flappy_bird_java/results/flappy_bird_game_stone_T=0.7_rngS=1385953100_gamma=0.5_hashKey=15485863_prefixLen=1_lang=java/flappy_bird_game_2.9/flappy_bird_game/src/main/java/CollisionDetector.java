/**
 * Detects collisions between the bird and pipes or ground/celling in the Flappy Bird game.
 * Implements pure collision detection rules without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Height of the game screen */
    private static final int SCREEN_HEIGHT = 600;
    
    /** Width of the game screen */
    private static final int SCREEN_WIDTH = 400;
    
    /** Height of the ground */
    private static final int GROUND_HEIGHT = 50;
    
    /** Radius of the bird (used for circular collision detection) */
    private static final int BIRD_RADIUS = 15;
    
    /**
     * Detects if there is a collision between the bird and pipes or ground/celling.
     * 
     * @param bird The bird object to check collision for
     * @param pipe The pipe object to check collision with
     * @return true if collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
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
            birdY + BIRD_RADIUS > 600 - bottomPipeHeight) {
            return true;
        }
        
        // Check collision with ground
        if (birdY + BIRD_RADIUS > SCREEN_HEIGHT - GROUND_HEIGHT) {
            return true;
        }
        
        // Check collision with ceiling
        if (birdY - BIRD_RADIUS < 0) {
            return true;
        }
        
        return false;
    }
}