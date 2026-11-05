/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    /** The list of snake segments represented as coordinates */
    private java.util.List<java.awt.Point> segments;
    
    /** The direction of snake movement */
    private Direction direction;
    
    /** The default initial size of the snake */
    private static final int INITIAL_SIZE = 3;
    
    /** The default starting position of the snake */
    private static final java.awt.Point INITIAL_POSITION = new java.awt.Point(10, 10);
    
    /**
     * Enum representing the possible directions of snake movement
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
    
    /**
     * Constructor initializes the snake with default values
     */
    public Snake() {
        this.segments = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        reset();
    }
    
    /**
     * Resets the snake to its initial state
     */
    public void reset() {
        segments.clear();
        // Initialize snake segments in a straight line
        for (int i = 0; i < INITIAL_SIZE; i++) {
            segments.add(new java.awt.Point(INITIAL_POSITION.x - i, INITIAL_POSITION.y));
        }
    }
    
    /**
     * Moves the snake one step in its current direction
     */
    public void move() {
        if (segments.isEmpty()) {
            return;
        }
        
        // Get the current head position
        java.awt.Point head = segments.get(0);
        java.awt.Point newHead = new java.awt.Point(head.x, head.y);
        
        // Update head position based on direction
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
        
        // Add new head position to the front
        segments.add(0, newHead);
        
        // Remove tail segment to maintain snake length
        segments.remove(segments.size() - 1);
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail
     */
    public void grow() {
        if (segments.isEmpty()) {
            return;
        }
        
        // Get the last segment (tail)
        java.awt.Point tail = segments.get(segments.size() - 1);
        
        // Add new segment at the tail position
        segments.add(new java.awt.Point(tail.x, tail.y));
    }
    
    /**
     * Changes the direction of the snake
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
     * Gets the head segment of the snake
     * 
     * @return The head segment as a Point
     */
    public java.awt.Point getHead() {
        if (segments.isEmpty()) {
            return null;
        }
        return segments.get(0);
    }
    
    /**
     * Gets all segments of the snake
     * 
     * @return List of snake segments
     */
    public java.util.List<java.awt.Point> getSegments() {
        return new java.util.ArrayList<>(segments);
    }
}