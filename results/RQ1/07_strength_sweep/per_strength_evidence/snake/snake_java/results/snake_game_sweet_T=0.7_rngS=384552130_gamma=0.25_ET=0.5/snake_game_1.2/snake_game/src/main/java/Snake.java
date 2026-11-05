/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    /** The list of snake segments */
    private java.util.List<java.awt.Point> segments;
    
    /** The current direction of the snake movement */
    private Direction direction;
    
    /** The next direction the snake should take */
    private Direction nextDirection;
    
    /**
     * Enum representing the possible directions for snake movement.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
    
    /**
     * Default constructor for the Snake class.
     * Initializes the snake with a default position and direction.
     */
    public Snake() {
        // Initialize snake with a single segment at the center of the map
        this.segments = new java.util.ArrayList<>();
        this.segments.add(new java.awt.Point(10, 10));
        this.direction = Direction.RIGHT;
        this.nextDirection = Direction.RIGHT;
    }
    
    /**
     * Moves the snake one step in its current direction.
     * Updates the position of each segment based on the previous segment's position.
     */
    public void move() {
        // Update direction to next direction
        this.direction = this.nextDirection;
        
        // Get the current head position
        java.awt.Point head = segments.get(0);
        
        // Calculate new head position based on direction
        java.awt.Point newHead = new java.awt.Point(head.x, head.y);
        switch (direction) {
            case UP:
                newHead.translate(0, -1);
                break;
            case DOWN:
                newHead.translate(0, 1);
                break;
            case LEFT:
                newHead.translate(-1, 0);
                break;
            case RIGHT:
                newHead.translate(1, 0);
                break;
        }
        
        // Add new head position to the beginning of the list
        segments.add(0, newHead);
        
        // Remove the last segment (tail) to simulate movement
        segments.remove(segments.size() - 1);
    }
    
    /**
     * Makes the snake grow by adding a new segment at the tail.
     * This is called when the snake eats food.
     */
    public void grow() {
        // Get the current tail position
        java.awt.Point tail = segments.get(segments.size() - 1);
        
        // Add a new segment at the tail position
        segments.add(tail);
    }
    
    /**
     * Gets the head of the snake.
     * 
     * @return The head position as a Point object
     */
    public java.awt.Point getHead() {
        return segments.get(0);
    }
    
    /**
     * Gets the current direction of the snake.
     * 
     * @return The current direction
     */
    public Direction getDirection() {
        return direction;
    }
    
    /**
     * Sets the next direction for the snake.
     * The actual direction change happens during the next move.
     * 
     * @param direction The new direction to set
     */
    public void setNextDirection(Direction direction) {
        // Prevent 180-degree turns
        if ((this.direction == Direction.UP && direction != Direction.DOWN) ||
            (this.direction == Direction.DOWN && direction != Direction.UP) ||
            (this.direction == Direction.LEFT && direction != Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && direction != Direction.LEFT)) {
            this.nextDirection = direction;
        }
    }
}