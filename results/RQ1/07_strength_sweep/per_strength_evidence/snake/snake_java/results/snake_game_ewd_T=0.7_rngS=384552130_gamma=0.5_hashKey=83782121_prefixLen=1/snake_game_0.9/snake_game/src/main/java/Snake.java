/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    // Default initial snake length
    private static final int INITIAL_LENGTH = 3;
    
    // Snake body segments represented as an array of coordinates
    private int[][] body;
    
    // Current direction of snake movement (0: up, 1: right, 2: down, 3: left)
    private int direction;
    
    // Initial snake head position
    private static final int[] INITIAL_HEAD = {10, 10};

    /**
     * Constructor initializes the snake with default values.
     */
    public Snake() {
        this.body = new int[INITIAL_LENGTH][2];
        this.direction = 1; // Start moving to the right
        
        // Initialize snake body segments
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body[i][0] = INITIAL_HEAD[0] - i;
            body[i][1] = INITIAL_HEAD[1];
        }
    }

    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // Save the current tail position before moving
        int[] tail = {body[body.length - 1][0], body[body.length - 1][1]};
        
        // Shift all body segments forward (except head)
        for (int i = body.length - 1; i > 0; i--) {
            body[i][0] = body[i - 1][0];
            body[i][1] = body[i - 1][1];
        }
        
        // Move the head based on current direction
        switch (direction) {
            case 0: // Up
                body[0][1]--;
                break;
            case 1: // Right
                body[0][0]++;
                break;
            case 2: // Down
                body[0][1]++;
                break;
            case 3: // Left
                body[0][0]--;
                break;
        }
    }

    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Create a new array with one additional element
        int[][] newBody = new int[body.length + 1][2];
        
        // Copy existing body segments
        for (int i = 0; i < body.length; i++) {
            newBody[i][0] = body[i][0];
            newBody[i][1] = body[i][1];
        }
        
        // Add new tail segment (same as old tail)
        newBody[newBody.length - 1][0] = body[body.length - 1][0];
        newBody[newBody.length - 1][1] = body[body.length - 1][1];
        
        // Replace the body with the new one
        body = newBody;
    }

    /**
     * Gets the head position of the snake.
     *
     * @return an array containing x and y coordinates of the snake's head
     */
    public int[] getHead() {
        return new int[]{body[0][0], body[0][1]};
    }

    /**
     * Sets the direction of the snake movement.
     *
     * @param direction the new direction (0: up, 1: right, 2: down, 3: left)
     */
    public void setDirection(int direction) {
        this.direction = direction;
    }

    /**
     * Gets the current direction of the snake.
     *
     * @return the current direction (0: up, 1: right, 2: down, 3: left)
     */
    public int getDirection() {
        return this.direction;
    }

    /**
     * Gets the entire body of the snake.
     *
     * @return a 2D array representing the snake's body segments
     */
    public int[][] getBody() {
        return this.body;
    }
}