/**
 * CollisionDetector class handles collision detection between the bird and pipes.
 * It provides methods to check if a collision has occurred.
 */
public class CollisionDetector {
    
    /**
     * Detects if the bird has collided with any pipe or the ground/ceiling.
     * 
     * @param bird the bird object to check collision for
     * @param pipes the list of pipes to check collision against
     * @return true if collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes) {
        // Get bird's position and dimensions
        double birdX = 100; // Assuming fixed x position for bird
        double birdY = bird.getYPosition();
        int birdWidth = bird.getWidth();
        int birdHeight = bird.getHeight();
        
        // Check collision with pipes
        for (Pipe pipe : pipes) {
            double pipeX = pipe.getXPosition();
            int pipeWidth = pipe.getWidth();
            int topPipeHeight = pipe.getTopPipeHeight();
            int bottomPipeHeight = pipe.getBottomPipeHeight();
            
            // Check if bird is within the pipe's horizontal range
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
        
        // Check collision with ground (y > 600 - birdHeight)
        if (birdY + birdHeight > 600) {
            return true;
        }
        
        // Check collision with ceiling (y < 0)
        if (birdY < 0) {
            return true;
        }
        
        return false;
    }
}