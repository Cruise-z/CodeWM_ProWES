/**
 * Detects collisions between game objects in the Flappy Bird game.
 * This class implements pure collision detection rules without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** The height of the game window */
    private static final int GAME_HEIGHT = 400;
    
    /** The width of the game window */
    private static final int GAME_WIDTH = 400;
    
    /**
     * Detects if the bird collides with the ground or ceiling.
     * 
     * @param bird the bird object to check collision for
     * @return true if collision with ground or ceiling occurs, false otherwise
     */
    public boolean detectGroundOrCeilingCollision(Bird bird) {
        double birdY = bird.getYPosition();
        int birdHeight = bird.getHeight();
        
        // Check collision with ground (bottom of the screen)
        if (birdY + birdHeight >= GAME_HEIGHT) {
            return true;
        }
        
        // Check collision with ceiling (top of the screen)
        if (birdY <= 0) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Detects if the bird collides with any pipe.
     * 
     * @param bird the bird object to check collision for
     * @param pipe the pipe object to check collision against
     * @return true if collision occurs, false otherwise
     */
    public boolean detectPipeCollision(Bird bird, Pipe pipe) {
        double birdX = 50; // Fixed bird x position as per typical game setup
        double birdY = bird.getYPosition();
        int birdWidth = bird.getWidth();
        int birdHeight = bird.getHeight();
        
        double pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getPipeWidth();
        double topPipeHeight = pipe.getTopPipeHeight();
        double bottomPipeHeight = pipe.getBottomPipeHeight();
        int pipeGap = pipe.getPipeGap();
        
        // Check collision with top pipe
        if (birdX + birdWidth > pipeX && 
            birdX < pipeX + pipeWidth && 
            birdY < topPipeHeight) {
            return true;
        }
        
        // Check collision with bottom pipe
        if (birdX + birdWidth > pipeX && 
            birdX < pipeX + pipeWidth && 
            birdY + birdHeight > GAME_HEIGHT - bottomPipeHeight) {
            return true;
        }
        
        return false;
    }
}