/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    // Default initial length of the snake
    private static final int INITIAL_LENGTH = 3;
    
    // Snake body segments represented as an array of coordinates
    private int[][] body;
    
    // Current direction of the snake movement
    private Direction direction;
    
    // Constructor initializes the snake with default values
    public Snake() {
        // Initialize the snake body with default positions
        this.body = new int[INITIAL_LENGTH][2];
        // Set initial position at the center of the map
        int startX = 10;
        int startY = 10;
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            this.body[i][0] = startX - i;
            this.body[i][1] = startY;
        }
        // Set initial direction to right
        this.direction = Direction.RIGHT;
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // Store the current head position
        int[] newHead = {body[0][0], body[0][1]};
        
        // Update head position based on direction
        switch (direction) {
            case UP:
                newHead[1] -= 1;
                break;
            case DOWN:
                newHead[1] += 1;
                break;
            case LEFT:
                newHead[0] -= 1;
                break;
            case RIGHT:
                newHead[0] += 1;
                break;
        }
        
        // Shift all body segments one position forward
        for (int i = body.length - 1; i > 0; i--) {
            body[i][0] = body[i-1][0];
            body[i][1] = body[i-1][1];
        }
        
        // Set the new head position
        body[0][0] = newHead[0];
        body[0][1] = newHead[1];
    }
    
    /**
     * Grows the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Create a new array with one additional segment
        int[][] newBody = new int[body.length + 1][2];
        
        // Copy existing segments
        for (int i = 0; i < body.length; i++) {
            newBody[i][0] = body[i][0];
            newBody[i][1] = body[i][1];
        }
        
        // Add new segment at the tail (last element)
        // The new segment will be at the same position as the old tail
        newBody[body.length][0] = body[body.length - 1][0];
        newBody[body.length][1] = body[body.length - 1][1];
        
        // Replace the old body with the new one
        this.body = newBody;
    }
    
    /**
     * Gets the head position of the snake.
     *
     * @return array containing x and y coordinates of the head
     */
    public int[] getHead() {
        return new int[]{body[0][0], body[0][1]};
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (can't reverse directly).
     *
     * @param direction new direction for the snake
     */
    public void setDirection(Direction direction) {
        // Prevent 180-degree turn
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
     * @return current direction of the snake
     */
    public Direction getDirection() {
        return this.direction;
    }
    
    /**
     * Gets all body segments of the snake.
     *
     * @return array of body segments
     */
    public int[][] getBody() {
        return this.body;
    }
    
    /**
     * Enum representing possible directions for snake movement.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}