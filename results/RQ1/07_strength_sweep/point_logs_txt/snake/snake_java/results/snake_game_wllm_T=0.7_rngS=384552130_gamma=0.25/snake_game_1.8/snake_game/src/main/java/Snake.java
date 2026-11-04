/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    /** The list of snake segments */
    private java.util.List<java.awt.Point> segments;
    
    /** The current direction of the snake movement */
    private Direction direction;
    
    /** The default size of the snake */
    private static final int INITIAL_SIZE = 3;
    
    /** The default starting position of the snake */
    private static final java.awt.Point INITIAL_POSITION = new java.awt.Point(10, 10);
    
    /** Enum representing possible directions for snake movement */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
    
    /**
     * Default constructor for Snake class.
     * Initializes the snake with default size and position.
     */
    public Snake() {
        this.segments = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        
        // Initialize snake with default size at initial position
        for (int i = 0; i < INITIAL_SIZE; i++) {
            segments.add(new java.awt.Point(INITIAL_POSITION.x - i, INITIAL_POSITION.y));
        }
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
        
        // Remove the tail segment to maintain snake length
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
     * Sets the direction of the snake movement.
     *
     * @param direction the new direction for the snake
     */
    public void setDirection(Direction direction) {
        this.direction = direction;
    }
    
    /**
     * Gets the current direction of the snake.
     *
     * @return the current direction of the snake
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
}