/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and position tracking.
 */
public class Snake {
    // Default snake length
    private static final int DEFAULT_LENGTH = 3;
    
    // Snake body segments represented as coordinates
    private int[][] body;
    
    // Current direction of the snake (1: right, -1: left, 2: down, -2: up)
    private int direction;
    
    // Default initial position
    private static final int INITIAL_X = 10;
    private static final int INITIAL_Y = 10;

    /**
     * Constructor for Snake class.
     * Initializes the snake with default values.
     */
    public Snake() {
        this.body = new int[DEFAULT_LENGTH][2];
        this.direction = 1; // Start moving to the right
        
        // Initialize snake body at starting position
        for (int i = 0; i < DEFAULT_LENGTH; i++) {
            body[i][0] = INITIAL_X - i;
            body[i][1] = INITIAL_Y;
        }
    }

    /**
     * Moves the snake one step in its current direction.
     * Updates the position of each segment based on the previous segment's position.
     */
    public void move() {
        // Save the tail position before moving
        int[] tail = {body[body.length - 1][0], body[body.length - 1][1]};
        
        // Move each segment to the position of the previous segment
        for (int i = body.length - 1; i > 0; i--) {
            body[i][0] = body[i - 1][0];
            body[i][1] = body[i - 1][1];
        }
        
        // Move the head based on current direction
        switch (direction) {
            case 1: // Right
                body[0][0]++;
                break;
            case -1: // Left
                body[0][0]--;
                break;
            case 2: // Down
                body[0][1]++;
                break;
            case -2: // Up
                body[0][1]--;
                break;
        }
    }

    /**
     * Grows the snake by adding a new segment at the tail.
     * The new segment is added at the same position as the current tail.
     */
    public void grow() {
        // Create a new array with one additional element
        int[][] newBody = new int[body.length + 1][2];
        
        // Copy existing body segments
        for (int i = 0; i < body.length; i++) {
            newBody[i][0] = body[i][0];
            newBody[i][1] = body[i][1];
        }
        
        // Add new segment at the tail position
        newBody[newBody.length - 1][0] = body[body.length - 1][0];
        newBody[newBody.length - 1][1] = body[body.length - 1][1];
        
        // Replace the old body with the new one
        body = newBody;
    }

    /**
     * Resets the snake to its initial state.
     * This includes resetting its position, direction, and length.
     */
    public void reset() {
        this.direction = 1; // Reset direction to right
        
        // Reinitialize snake body at starting position
        for (int i = 0; i < DEFAULT_LENGTH; i++) {
            body[i][0] = INITIAL_X - i;
            body[i][1] = INITIAL_Y;
        }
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
     * Sets the direction of the snake.
     *
     * @param direction The new direction (1: right, -1: left, 2: down, -2: up)
     */
    public void setDirection(int direction) {
        // Prevent 180-degree turns
        if ((this.direction == 1 && direction == -1) ||
            (this.direction == -1 && direction == 1) ||
            (this.direction == 2 && direction == -2) ||
            (this.direction == -2 && direction == 2)) {
            return;
        }
        this.direction = direction;
    }

    /**
     * Gets the current direction of the snake.
     *
     * @return The current direction (1: right, -1: left, 2: down, -2: up)
     */
    public int getDirection() {
        return direction;
    }

    /**
     * Gets the current body positions of the snake.
     *
     * @return A copy of the snake's body segments
     */
    public int[][] getBody() {
        // Return a deep copy to prevent external modification
        int[][] copy = new int[body.length][2];
        for (int i = 0; i < body.length; i++) {
            copy[i][0] = body[i][0];
            copy[i][1] = body[i][1];
        }
        return copy;
    }
}