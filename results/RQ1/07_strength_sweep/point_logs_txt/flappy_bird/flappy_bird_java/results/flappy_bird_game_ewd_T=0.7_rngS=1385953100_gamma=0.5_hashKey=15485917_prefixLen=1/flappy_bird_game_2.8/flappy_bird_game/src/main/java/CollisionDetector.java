/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * This class contains pure rules for collision detection without any side effects.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird has collided with any pipe.
     * 
     * @param bird The bird object to check collision for
     * @param pipes The list of pipes to check against
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe[] pipes) {
        // Get bird's bounding box
        double birdX = 0; // Bird is always at x=0 in this simplified model
        double birdY = bird.getYPosition();
        int birdWidth = bird.getWidth();
        int birdHeight = bird.getHeight();
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            if (pipe == null) {
                continue;
            }
            
            double pipeX = pipe.getXPosition();
            int pipeWidth = pipe.getPipeWidth();
            int topPipeHeight = pipe.getTopPipeHeight();
            int pipeGap = pipe.getPipeGap();
            
            // Check if bird's x position intersects with pipe x position
            if (birdX + birdWidth > pipeX && birdX < pipeX + pipeWidth) {
                // Check if bird's y position intersects with top pipe
                if (birdY < topPipeHeight) {
                    return true;
                }
                
                // Check if bird's y position intersects with bottom pipe
                if (birdY + birdHeight > topPipeHeight + pipeGap) {
                    return true;
                }
            }
        }
        
        return false;
    }
}