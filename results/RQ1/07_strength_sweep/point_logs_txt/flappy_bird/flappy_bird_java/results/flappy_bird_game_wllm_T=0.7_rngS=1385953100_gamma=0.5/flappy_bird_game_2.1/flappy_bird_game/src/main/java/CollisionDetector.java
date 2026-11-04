/**
 * CollisionDetector class handles collision detection between the bird and pipes.
 * It implements pure rules for detecting collisions in the Flappy Bird game.
 */
public class CollisionDetector {
    
    /** Default pipe width */
    private static final int PIPE_WIDTH = 50;
    
    /** Default bird width */
    private static final int BIRD_WIDTH = 30;
    
    /** Default bird height */
    private static final int BIRD_HEIGHT = 30;
    
    /** Default game height */
    private static final int GAME_HEIGHT = 600;
    
    /**
     * Detect collision between bird and pipe
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int pipeX = pipe.getXPosition();
        int gapPosition = pipe.getGapPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Check if bird is within pipe's horizontal range
        if (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + PIPE_WIDTH) {
            // Check if bird collides with top pipe
            if (birdY < topPipeHeight) {
                return true;
            }
            
            // Check if bird collides with bottom pipe
            if (birdY + BIRD_HEIGHT > gapPosition + topPipeHeight) {
                return true;
            }
        }
        
        // Check if bird hits the ground or ceiling
        if (birdY < 0 || birdY + BIRD_HEIGHT > GAME_HEIGHT) {
            return true;
        }
        
        return false;
    }
}