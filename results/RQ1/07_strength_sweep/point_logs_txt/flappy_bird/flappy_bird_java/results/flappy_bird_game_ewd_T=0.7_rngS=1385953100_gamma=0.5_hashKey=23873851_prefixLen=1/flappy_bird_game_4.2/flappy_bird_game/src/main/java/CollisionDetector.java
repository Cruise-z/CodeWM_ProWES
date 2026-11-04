/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * This is a pure rule implementation without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /**
     * Detects if the bird has collided with any pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird properties
        int birdX = bird.getX();
        int birdY = bird.getY();
        int birdRadius = bird.getRadius();
        
        // Get pipe properties
        int pipeX = pipe.getX();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int pipeWidth = pipe.getWidth();
        int pipeGap = pipe.getGap();
        
        // Check collision with top pipe
        if (birdX + birdRadius > pipeX && birdX - birdRadius < pipeX + pipeWidth &&
            birdY - birdRadius < topPipeHeight) {
            return true;
        }

        // Check collision with bottom pipe
        if (birdX + birdRadius > pipeX && birdX - birdRadius < pipeX + pipeWidth &&
            birdY + birdRadius > topPipeHeight + pipeGap) {
            return true;
        }

        return false;
    }
}