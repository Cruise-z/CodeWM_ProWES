/**
 * CollisionDetector class handles the collision detection logic for the Flappy Bird game.
 * It checks for collisions between the bird and pipes, as well as the bird and ground/floor.
 */
public class CollisionDetector {
    
    /** The height of the game window */
    private static final int GAME_HEIGHT = 600;
    
    /** The ground level position */
    private static final int GROUND_LEVEL = 550;

    /**
     * Detects if there is a collision between the bird and any pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position and dimensions
        double birdX = bird.getX();
        double birdY = bird.getY();
        int birdWidth = bird.getWidth();
        int birdHeight = bird.getHeight();
        
        // Get pipe's position and dimensions
        double pipeX = pipe.getX();
        double topPipeHeight = pipe.getTopHeight();
        double bottomPipeHeight = pipe.getBottomHeight();
        int pipeWidth = pipe.getWidth();
        int gap = pipe.getGap();
        
        // Check if bird's x position intersects with pipe's x position
        if (birdX + birdWidth > pipeX && birdX < pipeX + pipeWidth) {
            
            // Check if bird collides with top pipe
            if (birdY < topPipeHeight) {
                return true;
            }
            
            // Check if bird collides with bottom pipe
            if (birdY + birdHeight > GROUND_LEVEL - bottomPipeHeight) {
                return true;
            }
        }
        
        // Check if bird hits the ground
        if (birdY + birdHeight > GROUND_LEVEL) {
            return true;
        }
        
        // No collision detected
        return false;
    }
}