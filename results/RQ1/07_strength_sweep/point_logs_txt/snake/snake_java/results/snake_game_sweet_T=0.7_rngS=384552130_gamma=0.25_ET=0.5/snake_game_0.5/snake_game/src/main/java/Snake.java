/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    // Default snake initial position
    private static final int INITIAL_X = 10;
    private static final int INITIAL_Y = 10;
    
    // Snake body segments represented as an array of coordinates
    private int[][] body;
    
    // Current direction of the snake movement
    private Direction direction;
    
    // Initial snake length
    private static final int INITIAL_LENGTH = 3;
    
    /**
     * Constructor initializes the snake with default values.
     */
    public Snake() {
        // Initialize body with default length
        this.body = new int[INITIAL_LENGTH][2];
        
        // Set initial position for each segment
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body[i][0] = INITIAL_X - i;  // X coordinate decreases for initial body segments
            body[i][1] = INITIAL_Y;      // Y coordinate remains the same
        }
        
        // Set initial direction
        this.direction = Direction.RIGHT;
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // Save the current tail position before moving
        int[] tail = {body[body.length - 1][0], body[body.length - 1][1]};
        
        // Shift all body segments forward (from tail to head)
        for (int i = body.length - 1; i > 0; i--) {
            body[i][0] = body[i - 1][0];
            body[i][1] = body[i - 1][1];
        }
        
        // Move the head based on current direction
        switch (direction) {
            case UP:
                body[0][1] -= 1;
                break;
            case DOWN:
                body[0][1] += 1;
                break;
            case LEFT:
                body[0][0] -= 1;
                break;
            case RIGHT:
                body[0][0] += 1;
                break;
        }
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Create a new array with increased size
        int[][] newBody = new int[body.length + 1][2];
        
        // Copy existing body segments
        for (int i = 0; i < body.length; i++) {
            newBody[i][0] = body[i][0];
            newBody[i][1] = body[i][1];
        }
        
        // Add new segment at the tail position
        newBody[newBody.length - 1][0] = body[body.length - 1][0];
        newBody[newBody.length - 1][1] = body[body.length - 1][1];
        
        // Update body reference
        this.body = newBody;
    }
    
    /**
     * Gets the head position of the snake.
     *
     * @return An array containing x and y coordinates of the snake's head
     */
    public int[] getHead() {
        return new int[]{body[0][0], body[0][1]};
    }
    
    /**
     * Sets the direction of the snake movement.
     *
     * @param direction The new direction to set
     */
    public void setDirection(Direction direction) {
        // Prevent 180-degree turns
        if ((this.direction == Direction.UP && direction != Direction.DOWN) ||
            (this.direction == Direction.DOWN && direction != Direction.UP) ||
            (this.direction == Direction.LEFT && direction != Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && direction != Direction.LEFT)) {
            this.direction = direction;
        }
    }
    
    /**
     * Gets the current direction of the snake.
     *
     * @return The current direction of the snake
     */
    public Direction getDirection() {
        return this.direction;
    }
    
    /**
     * Gets the entire body of the snake.
     *
     * @return A copy of the snake's body segments
     */
    public int[][] getBody() {
        // Return a deep copy of the body array
        int[][] copy = new int[body.length][2];
        for (int i = 0; i < body.length; i++) {
            copy[i][0] = body[i][0];
            copy[i][1] = body[i][1];
        }
        return copy;
    }
    
    /**
     * Enum representing possible directions for snake movement.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}