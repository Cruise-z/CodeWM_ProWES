/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    // Default initial size of the snake
    private static final int INITIAL_SIZE = 3;
    
    // Snake body segments represented as an array of coordinates
    private int[][] body;
    
    // Current direction of the snake movement
    private Direction direction;
    
    // Constructor initializes the snake with default values
    public Snake() {
        // Initialize body with default size
        this.body = new int[INITIAL_SIZE][2];
        
        // Initialize direction to right
        this.direction = Direction.RIGHT;
        
        // Initialize snake at the center of the map
        int startX = 10;
        int startY = 10;
        
        // Fill the initial body segments
        for (int i = 0; i < INITIAL_SIZE; i++) {
            body[i][0] = startX - i;  // X coordinate
            body[i][1] = startY;      // Y coordinate
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // Get the current head position
        int[] head = getHead();
        
        // Calculate new head position based on direction
        int newHeadX = head[0];
        int newHeadY = head[1];
        
        switch (direction) {
            case UP:
                newHeadY--;
                break;
            case DOWN:
                newHeadY++;
                break;
            case LEFT:
                newHeadX--;
                break;
            case RIGHT:
                newHeadX++;
                break;
        }
        
        // Shift all body segments to the right (except tail)
        for (int i = body.length - 1; i > 0; i--) {
            body[i][0] = body[i - 1][0];
            body[i][1] = body[i - 1][1];
        }
        
        // Set the new head position
        body[0][0] = newHeadX;
        body[0][1] = newHeadY;
    }
    
    /**
     * Grows the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Create a new array with increased size
        int[][] newBody = new int[body.length + 1][2];
        
        // Copy existing body segments
        for (int i = 0; i < body.length; i++) {
            newBody[i][0] = body[i][0];
            newBody[i][1] = body[i][1];
        }
        
        // Add new segment at the tail (last element)
        int[] tail = getTail();
        newBody[newBody.length - 1][0] = tail[0];
        newBody[newBody.length - 1][1] = tail[1];
        
        // Update body reference
        this.body = newBody;
    }
    
    /**
     * Gets the head position of the snake.
     *
     * @return array containing x and y coordinates of the head
     */
    public int[] getHead() {
        return body[0];
    }
    
    /**
     * Gets the tail position of the snake.
     *
     * @return array containing x and y coordinates of the tail
     */
    public int[] getTail() {
        return body[body.length - 1];
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (e.g., from up to down).
     *
     * @param direction new direction to set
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
     * Enum representing possible directions for snake movement.
     */
    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}