/**
 * CollisionDetector class handles the detection of collisions between the bird and pipes.
 * It implements pure rule logic for determining game over conditions.
 */
public class CollisionDetector {
    
    /**
     * Detects if the bird has collided with any pipe or with the ground/ceiling.
     * 
     * @param bird the bird object
     * @param pipes the list of pipes to check for collision
     * @return true if collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes) {
        // Get bird's position and dimensions
        double birdX = 100; // Assuming fixed x position for bird
        double birdY = bird.getYPosition();
        int birdWidth = bird.getWidth();
        int birdHeight = bird.getHeight();
        
        // Check collision with ground or ceiling
        if (birdY + birdHeight > 600 || birdY < 0) {
            return true;
        }
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            double pipeX = pipe.getXPosition();
            int pipeWidth = Pipe.getPipeWidth();
            int topPipeHeight = pipe.getTopPipeHeight();
            int bottomPipeHeight = pipe.getBottomPipeHeight();
            
            // Check if bird is within pipe's horizontal range
            if (birdX + birdWidth > pipeX && birdX < pipeX + pipeWidth) {
                // Check collision with top pipe
                if (birdY < topPipeHeight) {
                    return true;
                }
                
                // Check collision with bottom pipe
                if (birdY + birdHeight > 600 - bottomPipeHeight) {
                    return true;
                }
            }
        }
        
        return false;
    }
}