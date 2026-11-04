/**
 * Detects collisions between game objects in the Flappy Bird game.
 * Implements pure collision detection rules without any side effects.
 */
public class CollisionDetector {
    
    /** Default size for collision detection boundaries */
    private static final int COLLISION_BOUNDARY = 5;
    
    /**
     * Detects if the bird collides with a pipe.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int pipeWidth = pipe.getPipeWidth();
        
        // Check collision with top pipe
        if (birdX + COLLISION_BOUNDARY > pipeX && 
            birdX < pipeX + pipeWidth && 
            birdY < topPipeHeight) {
            return true;
        }
        
        // Check collision with bottom pipe
        if (birdX + COLLISION_BOUNDARY > pipeX && 
            birdX < pipeX + pipeWidth && 
            birdY + COLLISION_BOUNDARY > 400 - bottomPipeHeight) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Detects if the bird collides with the ground or ceiling.
     * 
     * @param bird The bird object
     * @return true if collision with ground or ceiling occurs, false otherwise
     */
    public boolean detectGroundOrCeilingCollision(Bird bird) {
        int birdY = bird.getYPosition();
        
        // Check collision with ceiling (top of screen)
        if (birdY <= 0) {
            return true;
        }
        
        // Check collision with ground (bottom of screen)
        if (birdY >= 400) {
            return true;
        }
        
        return false;
    }
}