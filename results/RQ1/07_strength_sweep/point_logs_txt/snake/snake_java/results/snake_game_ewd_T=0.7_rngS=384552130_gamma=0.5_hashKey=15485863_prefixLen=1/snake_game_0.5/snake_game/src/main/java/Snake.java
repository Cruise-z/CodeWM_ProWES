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
        // Initialize body with default size
        this.body = new int[INITIAL_LENGTH][2];
        
        // Set initial direction to right
        this.direction = Direction.RIGHT;
        
        // Initialize snake at the center of the map
        // Assuming map size is 20x20 for simplicity
        int startX = 10;
        int startY = 10;
        
        // Fill the body with initial positions
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body[i][0] = startX - i;  // X coordinate
            body[i][1] = startY;      // Y coordinate
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // Store the current head position
        int[] head = getHead();
        
        // Calculate new head position based on direction
        int newX = head[0];
        int newY = head[1];
        
        switch (direction) {
            case UP:
                newY--;
                break;
            case DOWN:
                newY++;
                break;
            case LEFT:
                newX--;
                break;
            case RIGHT:
                newX++;
                break;
        }
        
        // Shift all body segments to the next position
        for (int i = body.length - 1; i > 0; i--) {
            body[i][0] = body[i - 1][0];
            body[i][1] = body[i - 1][1];
        }
        
        // Set new head position
        body[0][0] = newX;
        body[0][1] = newY;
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
        
        // Add new segment at the tail (last element)
        // The new segment should be at the same position as the old tail
        newBody[newBody.length - 1][0] = body[body.length - 1][0];
        newBody[newBody.length - 1][1] = body[body.length - 1][1];
        
        // Replace the old body with new one
        this.body = newBody;
    }
    
    /**
     * Gets the head position of the snake.
     *
     * @return an array containing [x, y] coordinates of the head
     */
    public int[] getHead() {
        return body[0];
    }
    
    /**
     * Gets the entire body of the snake.
     *
     * @return a 2D array representing all segments of the snake
     */
    public int[][] getBody() {
        return body;
    }
    
    /**
     * Sets the direction of the snake movement.
     *
     * @param direction the new direction to set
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