/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and position tracking.
 */
public class Snake {
    /** The x-coordinate of the snake's head */
    private int headX;
    
    /** The y-coordinate of the snake's head */
    private int headY;
    
    /** The current direction of the snake movement */
    private Direction direction;
    
    /** The length of the snake */
    private int length;
    
    /** The maximum length the snake can grow to */
    private static final int MAX_LENGTH = 100;
    
    /**
     * Enum representing the possible directions of snake movement.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
    
    /**
     * Default constructor for the Snake class.
     * Initializes the snake at the center of the map with initial direction and length.
     */
    public Snake() {
        // Initialize snake at center of map (assuming map size is 20x20)
        this.headX = 10;
        this.headY = 10;
        this.direction = Direction.RIGHT;
        this.length = 1;
    }
    
    /**
     * Moves the snake one step in its current direction.
     * Updates the head position accordingly.
     */
    public void move() {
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
    }
    
    /**
     * Increases the length of the snake by one.
     * This is called when the snake eats food.
     */
    public void grow() {
        if (length < MAX_LENGTH) {
            length++;
        }
    }
    
    /**
     * Checks if the snake has collided with itself.
     * 
     * @return true if the snake has collided with itself, false otherwise
     */
    public boolean checkSelfCollision() {
        // For simplicity, we assume collision happens if head moves to its own body
        // In a full implementation, we would track the entire body positions
        return false; // Placeholder for actual collision detection logic
    }
    
    /**
     * Gets the x-coordinate of the snake's head.
     *
     * @return the x-coordinate of the head
     */
    public int getHeadX() {
        return headX;
    }
    
    /**
     * Gets the y-coordinate of the snake's head.
     *
     * @return the y-coordinate of the head
     */
    public int getHeadY() {
        return headY;
    }
    
    /**
     * Sets the direction of the snake movement.
     *
     * @param direction the new direction for the snake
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
}