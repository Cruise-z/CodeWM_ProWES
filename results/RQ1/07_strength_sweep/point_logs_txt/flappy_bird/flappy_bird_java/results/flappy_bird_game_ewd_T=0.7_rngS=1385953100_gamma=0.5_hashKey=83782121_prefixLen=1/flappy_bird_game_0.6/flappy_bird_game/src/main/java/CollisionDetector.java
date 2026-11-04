/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * This class implements pure collision detection rules without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** The width of the bird */
    private static final int BIRD_WIDTH = 30;
    
    /** The height of the bird */
    private static final int BIRD_HEIGHT = 30;
    
    /** The height of the game window */
    private static final int GAME_HEIGHT = 400;
    
    /**
     * Detects if there is a collision between the bird and any pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position and dimensions
        double birdX = 100; // Assuming fixed x position for bird
        double birdY = bird.getYPosition();
        
        // Get pipe's position and dimensions
        double pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int pipeWidth = pipe.getWidth();
        int gapSize = pipe.getGapSize();
        
        // Check collision with top pipe
        if (birdX + BIRD_WIDTH > pipeX && 
            birdX < pipeX + pipeWidth &&
            birdY < topPipeHeight) {
            return true;
        }
        
        // Check collision with bottom pipe
        if (birdX + BIRD_WIDTH > pipeX && 
            birdX < pipeX + pipeWidth &&
            birdY + BIRD_HEIGHT > topPipeHeight + gapSize) {
            return true;
        }
        
        // Check collision with ground
        if (birdY + BIRD_HEIGHT > GAME_HEIGHT) {
            return true;
        }
        
        // Check collision with ceiling
        if (birdY < 0) {
            return true;
        }
        
        return false;
    }
}