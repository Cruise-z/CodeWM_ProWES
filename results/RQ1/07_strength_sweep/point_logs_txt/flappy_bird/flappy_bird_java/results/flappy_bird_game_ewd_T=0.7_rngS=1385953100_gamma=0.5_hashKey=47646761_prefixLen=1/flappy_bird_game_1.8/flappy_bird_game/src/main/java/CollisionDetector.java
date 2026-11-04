/**
 * Detects collisions between game objects in the Flappy Bird game.
 * Implements pure collision detection rules without side effects.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird collides with the ground.
     * 
     * @param bird the bird object
     * @return true if the bird hits the ground, false otherwise
     */
    public boolean checkGroundCollision(Bird bird) {
        return bird.getY() + bird.getHeight() > 400;
    }
    
    /**
     * Checks if the bird collides with the ceiling.
     * 
     * @param bird the bird object
     * @return true if the bird hits the ceiling, false otherwise
     */
    public boolean checkCeilingCollision(Bird bird) {
        return bird.getY() < 0;
    }
    
    /**
     * Checks if the bird collides with a pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean checkPipeCollision(Bird bird, Pipe pipe) {
        // Get bird boundaries
        double birdLeft = 50;  // Fixed x position of bird
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getY();
        double birdBottom = bird.getY() + bird.getHeight();
        
        // Get pipe boundaries
        double pipeLeft = pipe.getX();
        double pipeRight = pipe.getX() + pipe.getWidth();
        double pipeTopHeight = pipe.getTopHeight();
        double pipeBottomY = pipe.getBottomPipeY();
        
        // Check collision with top pipe
        boolean topPipeCollision = 
            birdRight > pipeLeft && 
            birdLeft < pipeRight && 
            birdBottom > 0 && 
            birdTop < pipeTopHeight;
            
        // Check collision with bottom pipe
        boolean bottomPipeCollision = 
            birdRight > pipeLeft && 
            birdLeft < pipeRight && 
            birdBottom > pipeBottomY && 
            birdTop < 400;
            
        return topPipeCollision || bottomPipeCollision;
    }
    
    /**
     * Checks if the bird has passed a pipe for scoring.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if bird has passed the pipe, false otherwise
     */
    public boolean checkScorePass(Bird bird, Pipe pipe) {
        // Bird passes pipe when it crosses the pipe's x position
        return pipe.getX() + pipe.getWidth() < 50 && pipe.getX() + pipe.getWidth() > 50 - 3;
    }
}