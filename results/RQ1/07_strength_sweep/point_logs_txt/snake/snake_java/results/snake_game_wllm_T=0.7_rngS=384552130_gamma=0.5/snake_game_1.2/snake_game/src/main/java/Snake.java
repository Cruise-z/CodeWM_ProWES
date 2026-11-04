/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    /** The list of snake segments */
    private java.util.List<java.awt.Point> segments;
    
    /** The direction the snake is currently moving */
    private Direction direction;
    
    /** The direction the snake will move next */
    private Direction nextDirection;
    
    /** Default snake length */
    private static final int INITIAL_LENGTH = 3;
    
    /** Default snake position */
    private static final java.awt.Point INITIAL_POSITION = new java.awt.Point(10, 10);
    
    /**
     * Enum representing the possible directions the snake can move.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
    
    /**
     * Constructor initializes the snake with default values.
     */
    public Snake() {
        this.segments = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        this.nextDirection = Direction.RIGHT;
        
        // Initialize snake with default length
        initializeSnake();
    }
    
    /**
     * Initializes the snake with default segments.
     */
    private void initializeSnake() {
        // Clear existing segments
        segments.clear();
        
        // Add initial segments
        java.awt.Point head = new java.awt.Point(INITIAL_POSITION.x, INITIAL_POSITION.y);
        segments.add(head);
        
        // Add body segments
        for (int i = 1; i < INITIAL_LENGTH; i++) {
            java.awt.Point segment = new java.awt.Point(head.x - i, head.y);
            segments.add(segment);
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     */
    public void move() {
        // Update direction
        direction = nextDirection;
        
        // Get current head position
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
        
        // Add new head to the front
        segments.add(0, newHead);
        
        // Remove tail segment (unless growing)
        segments.remove(segments.size() - 1);
    }
    
    /**
     * Makes the snake grow by adding a new segment at the tail.
     */
    public void grow() {
        // Get the tail segment
        java.awt.Point tail = segments.get(segments.size() - 1);
        
        // Add new segment at the tail position
        segments.add(tail);
    }
    
    /**
     * Sets the next direction for the snake.
     * Prevents 180-degree turns.
     *
     * @param direction The new direction to set
     */
    public void setDirection(Direction direction) {
        // Prevent 180-degree turns
        if ((this.direction == Direction.UP && direction == Direction.DOWN) ||
            (this.direction == Direction.DOWN && direction == Direction.UP) ||
            (this.direction == Direction.LEFT && direction == Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && direction == Direction.LEFT)) {
            return;
        }
        
        this.nextDirection = direction;
    }
    
    /**
     * Gets the head segment of the snake.
     *
     * @return The head segment as a Point
     */
    public java.awt.Point getHead() {
        return segments.get(0);
    }
    
    /**
     * Gets all segments of the snake.
     *
     * @return A list of all snake segments
     */
    public java.util.List<java.awt.Point> getSegments() {
        return new java.util.ArrayList<>(segments);
    }
}