/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    /** The list of snake segments */
    private java.util.List<java.awt.Point> segments;
    
    /** The direction of the snake's movement */
    private Direction direction;
    
    /** The default size of the snake */
    private static final int DEFAULT_SIZE = 3;
    
    /** The initial direction of the snake */
    private static final Direction INITIAL_DIRECTION = Direction.RIGHT;

    /**
     * Constructor for Snake class.
     * Initializes the snake with default size and position.
     */
    public Snake() {
        this.segments = new java.util.ArrayList<>();
        this.direction = INITIAL_DIRECTION;
        
        // Initialize snake with default size at the center of the map
        int startX = 10;
        int startY = 10;
        for (int i = 0; i < DEFAULT_SIZE; i++) {
            segments.add(new java.awt.Point(startX - i, startY));
        }
    }
    
    /**
     * Moves the snake in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        if (segments.isEmpty()) {
            return;
        }
        
        // Get the current head position
        java.awt.Point head = segments.get(0);
        
        // Calculate new head position based on direction
        java.awt.Point newHead = new java.awt.Point(head.x, head.y);
        switch (direction) {
            case UP:
                newHead.y--;
                break;
            case DOWN:
                newHead.y++;
                break;
            case LEFT:
                newHead.x--;
                break;
            case RIGHT:
                newHead.x++;
                break;
        }
        
        // Add new head position
        segments.add(0, newHead);
        
        // Remove the tail segment
        segments.remove(segments.size() - 1);
    }
    
    /**
     * Grows the snake by adding a new segment at the tail.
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
     * Changes the direction of the snake.
     * Prevents 180-degree turns (can't go directly opposite).
     *
     * @param newDirection the new direction to set
     */
    public void changeDirection(Direction newDirection) {
        // Prevent 180-degree turns
        if ((this.direction == Direction.UP && newDirection == Direction.DOWN) ||
            (this.direction == Direction.DOWN && newDirection == Direction.UP) ||
            (this.direction == Direction.LEFT && newDirection == Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && newDirection == Direction.LEFT)) {
            return;
        }
        
        this.direction = newDirection;
    }
    
    /**
     * Gets the head position of the snake.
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
     * Gets all segments of the snake.
     *
     * @return the list of segments
     */
    public java.util.List<java.awt.Point> getSegments() {
        return new java.util.ArrayList<>(segments);
    }
    
    /**
     * Checks if the snake has collided with itself.
     *
     * @return true if collision with self occurred, false otherwise
     */
    public boolean checkSelfCollision() {
        if (segments.size() < 2) {
            return false;
        }
        
        java.awt.Point head = segments.get(0);
        for (int i = 1; i < segments.size(); i++) {
            if (head.equals(segments.get(i))) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Enum representing the possible directions of snake movement.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}