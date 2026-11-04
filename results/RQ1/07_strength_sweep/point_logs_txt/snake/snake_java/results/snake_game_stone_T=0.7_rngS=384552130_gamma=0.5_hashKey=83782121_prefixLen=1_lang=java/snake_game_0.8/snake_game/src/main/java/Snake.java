/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    // Default initial position of the snake
    private static final int INITIAL_X = 10;
    private static final int INITIAL_Y = 10;
    
    // Snake body segments (head is at index 0)
    private java.util.List<java.awt.Point> segments;
    
    // Direction of snake movement
    private Direction direction;
    
    /**
     * Constructor initializes the snake with a default position and direction.
     */
    public Snake() {
        this.segments = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        
        // Initialize snake with one segment at the starting position
        this.segments.add(new java.awt.Point(INITIAL_X, INITIAL_Y));
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        if (segments.isEmpty()) {
            return;
        }
        
        // Get the current head position
        java.awt.Point head = segments.get(0);
        java.awt.Point newHead = new java.awt.Point(head.x, head.y);
        
        // Calculate new head position based on direction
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
        
        // Add new head position
        segments.add(0, newHead);
        
        // Remove the tail (last segment)
        segments.remove(segments.size() - 1);
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        if (segments.isEmpty()) {
            return;
        }
        
        // Get the tail position
        java.awt.Point tail = segments.get(segments.size() - 1);
        
        // Add new segment at the tail position
        segments.add(new java.awt.Point(tail.x, tail.y));
    }
    
    /**
     * Gets the head of the snake.
     *
     * @return the head position as a Point
     */
    public java.awt.Point getHead() {
        if (segments.isEmpty()) {
            return null;
        }
        return segments.get(0);
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (can't go directly opposite to current direction).
     *
     * @param direction the new direction to set
     */
    public void setDirection(Direction direction) {
        // Prevent 180-degree turn
        if ((this.direction == Direction.UP && direction == Direction.DOWN) ||
            (this.direction == Direction.DOWN && direction == Direction.UP) ||
            (this.direction == Direction.LEFT && direction == Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && direction == Direction.LEFT)) {
            return;
        }
        
        this.direction = direction;
    }
    
    /**
     * Gets the current direction of the snake.
     *
     * @return the current direction
     */
    public Direction getDirection() {
        return this.direction;
    }
    
    /**
     * Gets all segments of the snake.
     *
     * @return list of snake segments
     */
    public java.util.List<java.awt.Point> getSegments() {
        return new java.util.ArrayList<>(this.segments);
    }
    
    /**
     * Checks if the snake has collided with itself.
     *
     * @return true if snake collides with itself, false otherwise
     */
    public boolean collidesWithSelf() {
        if (segments.isEmpty()) {
            return false;
        }
        
        java.awt.Point head = segments.get(0);
        
        // Check if head collides with any other segment
        for (int i = 1; i < segments.size(); i++) {
            if (head.equals(segments.get(i))) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Enum representing possible directions for the snake to move.
     */
    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}