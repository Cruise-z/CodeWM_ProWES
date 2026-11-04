/**
 * Bird class represents the bird entity in the Flappy Bird game.
 * It handles the bird's movement and position within the game.
 */
public class Bird {
    /** Default x position of the bird */
    private static final int DEFAULT_X_POSITION = 100;
    /** Default y position of the bird */
    private static final int DEFAULT_Y_POSITION = 300;
    /** Default velocity of the bird */
    private static final int DEFAULT_VELOCITY = 0;
    /** Gravity effect on the bird */
    private static final int GRAVITY = 1;
    /** Jump force applied when bird flaps */
    private static final int JUMP_FORCE = -10;
    
    /** Current x position of the bird */
    private int xPosition;
    /** Current y position of the bird */
    private int yPosition;
    /** Current vertical velocity of the bird */
    private int velocity;

    /**
     * Constructor initializes the bird at default position.
     */
    public Bird() {
        this.xPosition = DEFAULT_X_POSITION;
        this.yPosition = DEFAULT_Y_POSITION;
        this.velocity = DEFAULT_VELOCITY;
    }

    /**
     * Move the bird according to its current velocity and gravity.
     * This method updates the bird's y position based on physics.
     */
    public void move() {
        // Apply gravity to the velocity
        velocity += GRAVITY;
        
        // Update the y position based on velocity
        yPosition += velocity;
    }

    /**
     * Make the bird flap upward.
     * This reduces the vertical velocity to simulate a jump.
     */
    public void flap() {
        velocity = JUMP_FORCE;
    }

    /**
     * Get the current x position of the bird.
     * 
     * @return x position of the bird
     */
    public int getXPosition() {
        return xPosition;
    }

    /**
     * Get the current y position of the bird.
     * 
     * @return y position of the bird
     */
    public int getYPosition() {
        return yPosition;
    }

    /**
     * Get the current velocity of the bird.
     * 
     * @return velocity of the bird
     */
    public int getVelocity() {
        return velocity;
    }
}