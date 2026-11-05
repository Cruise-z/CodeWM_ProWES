/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird has collided with any pipe.
     * 
     * @param bird The bird object to check collision for
     * @param pipes The list of pipes to check collision against
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe[] pipes) {
        // Get bird properties for collision detection
        int birdX = bird.getX();
        int birdY = bird.getY();
        int birdRadius = bird.getRadius();
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            // Skip pipes that have been passed
            if (pipe.isPassed()) {
                continue;
            }
            
            // Get pipe properties
            int pipeX = pipe.getX();
            int topPipeHeight = pipe.getTopPipeHeight();
            int bottomPipeHeight = pipe.getBottomPipeHeight();
            int pipeWidth = pipe.getWidth();
            int gap = pipe.getGap();
            
            // Check if bird is within the horizontal bounds of the pipe
            if (birdX + birdRadius > pipeX && birdX - birdRadius < pipeX + pipeWidth) {
                // Check collision with top pipe
                if (birdY - birdRadius < topPipeHeight) {
                    return true;
                }
                
                // Check collision with bottom pipe
                if (birdY + birdRadius > topPipeHeight + gap) {
                    return true;
                }
            }
        }
        
        // No collision detected
        return false;
    }
}