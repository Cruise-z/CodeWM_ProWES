/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default game window width */
    private static final int GAME_WINDOW_WIDTH = 400;
    
    /** Default game window height */
    private static final int GAME_WINDOW_HEIGHT = 400;
    
    /** Default bird width */
    private static final int BIRD_WIDTH = 30;
    
    /** Default bird height */
    private static final int BIRD_HEIGHT = 30;
    
    /**
     * Detects if there is a collision between the bird and any pipe.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe's position and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeY = pipe.getTopPipeY();
        int bottomPipeY = pipe.getBottomPipeY();
        int pipeWidth = pipe.getPipeWidth();
        int pipeHeight = pipe.getPipeHeight();
        
        // Check if bird's bounding box intersects with top pipe
        if (birdX + BIRD_WIDTH > pipeX && 
            birdX < pipeX + pipeWidth && 
            birdY + BIRD_HEIGHT > 0 && 
            birdY < topPipeY) {
            return true;
        }
        
        // Check if bird's bounding box intersects with bottom pipe
        if (birdX + BIRD_WIDTH > pipeX && 
            birdX < pipeX + pipeWidth && 
            birdY + BIRD_HEIGHT > bottomPipeY && 
            birdY < GAME_WINDOW_HEIGHT) {
            return true;
        }
        
        // Check if bird hits the ground or ceiling
        if (birdY <= 0 || birdY + BIRD_HEIGHT >= GAME_WINDOW_HEIGHT) {
            return true;
        }
        
        return false;
    }
}