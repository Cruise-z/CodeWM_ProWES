/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any side effects.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird has collided with any pipe or with the ground or ceiling.
     * 
     * @param bird the bird object to check for collisions
     * @param pipes the list of pipes to check for collisions
     * @return true if a collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes) {
        // Get bird's position and dimensions
        double birdX = 50; // Fixed x position for the bird (assumed to be at x=50)
        double birdY = bird.getYPosition();
        int birdWidth = bird.getWidth();
        int birdHeight = bird.getHeight();
        
        // Check collision with ground or ceiling
        if (birdY <= 0 || birdY + birdHeight >= 400) {
            return true;
        }
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            double pipeX = pipe.getXPosition();
            int pipeWidth = pipe.getWidth();
            int topPipeHeight = pipe.getTopPipeHeight();
            int bottomPipeY = pipe.getBottomPipeY();
            int bottomPipeHeight = pipe.getBottomPipeHeight();
            
            // Check if bird is within pipe's horizontal range
            if (birdX + birdWidth > pipeX && birdX < pipeX + pipeWidth) {
                // Check collision with top pipe
                if (birdY < topPipeHeight) {
                    return true;
                }
                
                // Check collision with bottom pipe
                if (birdY + birdHeight > bottomPipeY) {
                    return true;
                }
            }
        }
        
        return false;
    }
}