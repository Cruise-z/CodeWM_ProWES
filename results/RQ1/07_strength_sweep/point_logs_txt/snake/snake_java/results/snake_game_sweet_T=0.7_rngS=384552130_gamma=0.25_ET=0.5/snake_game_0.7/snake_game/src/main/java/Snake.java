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
    private int length;
    private Direction direction;
    
    /**
     * Constructor initializes the snake with default values.
     */
    public Snake() {
        // Initialize snake with default length of 3
        this.body = new int[3][2];
        this.length = 3;
        this.direction = Direction.RIGHT;
        
        // Set initial positions for the snake body
        // Head at initial position
        body[0][0] = INITIAL_X;
        body[0][1] = INITIAL_Y;
        
        // Body segments follow the head
        body[1][0] = INITIAL_X - 1;
        body[1][1] = INITIAL_Y;
        
        body[2][0] = INITIAL_X - 2;
        body[2][1] = INITIAL_Y;
    }
    
    /**
     * Moves the snake in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // Shift all body segments except the head
        for (int i = length - 1; i > 0; i--) {
            body[i][0] = body[i-1][0];
            body[i][1] = body[i-1][1];
        }
        
        // Move the head based on direction
        switch (direction) {
            case UP:
                body[0][1]--;
                break;
            case DOWN:
                body[0][1]++;
                break;
            case LEFT:
                body[0][0]--;
                break;
            case RIGHT:
                body[0][0]++;
                break;
        }
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Increase the length
        length++;
        
        // Create a new array with increased size
        int[][] newBody = new int[length][2];
        
        // Copy existing segments
        for (int i = 0; i < length - 1; i++) {
            newBody[i][0] = body[i][0];
            newBody[i][1] = body[i][1];
        }
        
        // Add new segment at the tail (same position as last segment)
        newBody[length - 1][0] = body[length - 2][0];
        newBody[length - 1][1] = body[length - 2][1];
        
        // Replace the old body with new one
        body = newBody;
    }
    
    /**
     * Gets the head position of the snake.
     *
     * @return An array containing x and y coordinates of the head
     */
    public int[] getHead() {
        return new int[]{body[0][0], body[0][1]};
    }
    
    /**
     * Sets the direction of the snake movement.
     *
     * @param direction The new direction for the snake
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
        return direction;
    }
    
    /**
     * Gets the current length of the snake.
     *
     * @return The length of the snake
     */
    public int getLength() {
        return length;
    }
    
    /**
     * Gets the body segments of the snake.
     *
     * @return A copy of the body segments array
     */
    public int[][] getBody() {
        // Return a deep copy of the body array to prevent external modification
        int[][] copy = new int[length][2];
        for (int i = 0; i < length; i++) {
            copy[i][0] = body[i][0];
            copy[i][1] = body[i][1];
        }
        return copy;
    }
}