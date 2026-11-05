/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default height of the game window */
    private static final int GAME_HEIGHT = 400;
    
    /** Default width of the game window */
    private static final int GAME_WIDTH = 400;
    
    /** Default radius of the bird (used for collision detection) */
    private static final int BIRD_RADIUS = 15;
    
    /**
     * Detects if there is a collision between the bird and any pipe.
     * 
     * @param bird The bird object to check collision for
     * @param pipe The pipe object to check collision against
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe properties
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int pipeWidth = pipe.getWidth();
        int pipeGap = pipe.getPipeGap();
        
        // Check collision with top pipe
        if (birdX + BIRD_RADIUS > pipeX && 
            birdX - BIRD_RADIUS < pipeX + pipeWidth &&
            birdY - BIRD_RADIUS < topPipeHeight) {
            return true;
        }
        
        // Check collision with bottom pipe
        if (birdX + BIRD_RADIUS > pipeX && 
            birdX - BIRD_RADIUS < pipeX + pipeWidth &&
            birdY + BIRD_RADIUS > topPipeHeight + pipeGap) {
            return true;
        }
        
        // Check if bird hits the ground or ceiling
        if (birdY - BIRD_RADIUS < 0 || birdY + BIRD_RADIUS > GAME_HEIGHT) {
            return true;
        }
        
        return false;
    }
}