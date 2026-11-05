/**
 * CollisionDetector class handles the detection of collisions between the bird and pipes.
 * It provides methods to check if a collision has occurred based on the positions and sizes of the bird and pipes.
 */
public class CollisionDetector {
    
    /**
     * Detects if the bird has collided with a pipe or the ground.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird properties
        double birdX = 100; // Assuming bird starts at x=100, this should be passed in or accessed via getter
        double birdY = bird.getYPosition();
        int birdWidth = bird.getWidth();
        int birdHeight = bird.getHeight();
        
        // Get pipe properties
        double pipeX = pipe.getXPosition();
        int pipeWidth = Pipe.getPipeWidth();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int pipeGap = Pipe.getPipeGap();
        
        // Check collision with top pipe
        if (birdX + birdWidth > pipeX && 
            birdX < pipeX + pipeWidth && 
            birdY < topPipeHeight) {
            return true;
        }
        
        // Check collision with bottom pipe
        if (birdX + birdWidth > pipeX && 
            birdX < pipeX + pipeWidth && 
            birdY + birdHeight > 600 - bottomPipeHeight) {
            return true;
        }
        
        // Check collision with ground
        if (birdY + birdHeight > 600) {
            return true;
        }
        
        // Check collision with ceiling
        if (birdY < 0) {
            return true;
        }
        
        return false;
    }
}