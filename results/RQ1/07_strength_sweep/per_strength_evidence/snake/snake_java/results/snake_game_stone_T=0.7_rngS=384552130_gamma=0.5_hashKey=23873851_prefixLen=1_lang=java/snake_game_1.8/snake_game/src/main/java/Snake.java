/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    // Default snake initial length
    private static final int INITIAL_LENGTH = 3;
    
    // Snake body segments represented as a simple array of coordinates
    private int[][] body;
    
    // Current direction of snake movement
    private Direction direction;
    
    // Initial snake head position
    private int headX;
    private int headY;

    /**
     * Constructor initializes the snake with default values.
     */
    public Snake() {
        // Initialize snake body with default length
        this.body = new int[INITIAL_LENGTH][2];
        
        // Set initial position at center of map
        this.headX = 10;
        this.headY = 10;
        
        // Initialize body segments
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body[i][0] = headX - i;
            body[i][1] = headY;
        }
        
        // Set initial direction to right
        this.direction = Direction.RIGHT;
    }

    /**
     * Moves the snake one step in its current direction.
     * Updates the positions of all body segments accordingly.
     */
    public void move() {
        // Store current head position
        int prevHeadX = headX;
        int prevHeadY = headY;
        
        // Update head position based on direction
        switch (direction) {
            case UP:
                headY--;
                break;
            case DOWN:
                headY++;
                break;
            case LEFT:
                headX--;
                break;
            case RIGHT:
                headX++;
                break;
        }
        
        // Shift body segments: each segment takes position of previous segment
        for (int i = body.length - 1; i > 0; i--) {
            body[i][0] = body[i-1][0];
            body[i][1] = body[i-1][1];
        }
        
        // Update head position
        body[0][0] = headX;
        body[0][1] = headY;
    }

    /**
     * Increases the snake's length by adding a new segment at the tail.
     */
    public void grow() {
        // Create new array with increased size
        int[][] newBody = new int[body.length + 1][2];
        
        // Copy existing body segments
        for (int i = 0; i < body.length; i++) {
            newBody[i][0] = body[i][0];
            newBody[i][1] = body[i][1];
        }
        
        // Add new segment at tail (last segment's position)
        newBody[body.length][0] = body[body.length - 1][0];
        newBody[body.length][1] = body[body.length - 1][1];
        
        // Update reference
        body = newBody;
    }

    /**
     * Gets the current head position of the snake.
     *
     * @return An array containing [x, y] coordinates of the snake head
     */
    public int[] getHead() {
        return new int[]{headX, headY};
    }

    /**
     * Sets the direction of snake movement.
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
     * Gets the current direction of snake movement.
     *
     * @return The current direction of the snake
     */
    public Direction getDirection() {
        return direction;
    }

    /**
     * Gets all body segments of the snake.
     *
     * @return A copy of the body segments array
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

    /**
     * Enum representing possible directions for snake movement.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}