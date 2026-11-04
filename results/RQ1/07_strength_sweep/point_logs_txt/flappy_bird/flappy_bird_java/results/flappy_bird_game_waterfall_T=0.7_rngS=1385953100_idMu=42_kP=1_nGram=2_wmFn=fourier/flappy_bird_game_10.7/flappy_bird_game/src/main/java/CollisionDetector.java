/**
 * CollisionDetector class handles the detection of collisions between the bird and pipes.
 * It implements pure rule logic without any environment dependencies.
 */
public class CollisionDetector {
    
    /** Default height of the game screen */
    private static final int GAME_HEIGHT = 400;
    
    /** Default width of the game screen */
    private static final int GAME_WIDTH = 400;
    
    /** Default size of the bird */
    private static final int BIRD_SIZE = 20;
    
    /**
     * Detects collision between the bird and pipes.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe position and dimensions
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getWidth();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gap = pipe.getGap();
        
        // Check if bird is within the pipe's horizontal range
        if (birdX + BIRD_SIZE > pipeX && birdX < pipeX + pipeWidth) {
            // Check if bird hits top pipe
            if (birdY < topPipeHeight) {
                return true;
            }
            
            // Check if bird hits bottom pipe
            if (birdY + BIRD_SIZE > topPipeHeight + gap) {
                return true;
            }
        }
        
        // Check if bird hits the ground or ceiling
        if (birdY < 0 || birdY + BIRD_SIZE > GAME_HEIGHT) {
            return true;
        }
        
        return false;
    }
}