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
        this.body = new int[100][2]; // Assuming max length of 100
        this.length = 3;
        this.direction = Direction.RIGHT;
        
        // Initialize snake body at starting position
        for (int i = 0; i < length; i++) {
            body[i][0] = INITIAL_X - i;
            body[i][1] = INITIAL_Y;
        }
    }
    
    /**
     * Moves the snake in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // Shift all body segments except the head
        for (int i = length - 1; i > 0; i--) {
            body[i][0] = body[i - 1][0];
            body[i][1] = body[i - 1][1];
        }
        
        // Move the head based on current direction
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
     * Increases the length of the snake by one segment.
     * The new segment is added at the tail position.
     */
    public void grow() {
        // Increase snake length
        length++;
        
        // Add new segment at the tail position
        int tailIndex = length - 1;
        body[tailIndex][0] = body[tailIndex - 1][0];
        body[tailIndex][1] = body[tailIndex - 1][1];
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
     * @return A copy of the snake's body segments
     */
    public int[][] getBody() {
        // Return a copy of the body array to prevent external modification
        int[][] result = new int[length][2];
        for (int i = 0; i < length; i++) {
            result[i][0] = body[i][0];
            result[i][1] = body[i][1];
        }
        return result;
    }
}