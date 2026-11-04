/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default boundary height for collision detection */
    private static final int GROUND_HEIGHT = 400;
    /** Default boundary height for ceiling collision */
    private static final int CEILING_HEIGHT = 0;
    
    /**
     * Detects if there is a collision between the bird and pipes.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Check if bird hits the ground or ceiling
        if (bird.getYPosition() >= GROUND_HEIGHT || bird.getYPosition() <= CEILING_HEIGHT) {
            return true;
        }
        
        // Check if bird hits the pipe
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getPipeWidth();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Check collision with top pipe
        if (birdX + 20 > pipeX && birdX < pipeX + pipeWidth) {
            if (birdY < topPipeHeight) {
                return true;
            }
        }
        
        // Check collision with bottom pipe
        if (birdX + 20 > pipeX && birdX < pipeX + pipeWidth) {
            if (birdY + 20 > 400 - bottomPipeHeight) {
                return true;
            }
        }
        
        return false;
    }
}