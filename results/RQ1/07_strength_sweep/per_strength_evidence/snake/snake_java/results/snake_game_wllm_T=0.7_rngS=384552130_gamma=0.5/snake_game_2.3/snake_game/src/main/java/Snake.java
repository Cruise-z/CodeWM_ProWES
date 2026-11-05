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
    private static final int INITIAL_SIZE = 3;
    
    /** The default starting position of the snake */
    private static final java.awt.Point INITIAL_POSITION = new java.awt.Point(10, 10);
    
    /** Enum representing possible directions of movement */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
    
    /**
     * Constructor for the Snake class.
     * Initializes the snake with a default size and position.
     */
    public Snake() {
        this.segments = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        
        // Initialize the snake with default size
        initializeSnake();
    }
    
    /**
     * Initializes the snake with its initial segments.
     */
    private void initializeSnake() {
        // Clear existing segments
        this.segments.clear();
        
        // Add initial segments in a straight line
        for (int i = 0; i < INITIAL_SIZE; i++) {
            this.segments.add(new java.awt.Point(INITIAL_POSITION.x - i, INITIAL_POSITION.y));
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        if (this.segments.isEmpty()) {
            return;
        }
        
        // Get the current head position
        java.awt.Point head = this.segments.get(0);
        
        // Calculate new head position based on direction
        java.awt.Point newHead = new java.awt.Point(head.x, head.y);
        switch (this.direction) {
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
        
        // Add new head position at the beginning
        this.segments.add(0, newHead);
        
        // Remove the tail segment (last element)
        this.segments.remove(this.segments.size() - 1);
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        if (this.segments.isEmpty()) {
            return;
        }
        
        // Get the tail position
        java.awt.Point tail = this.segments.get(this.segments.size() - 1);
        
        // Add new segment at the tail position
        this.segments.add(new java.awt.Point(tail.x, tail.y));
    }
    
    /**
     * Gets the head segment of the snake.
     *
     * @return The head segment as a Point
     */
    public java.awt.Point getHead() {
        if (this.segments.isEmpty()) {
            return null;
        }
        return this.segments.get(0);
    }
    
    /**
     * Gets the current direction of the snake.
     *
     * @return The direction of the snake
     */
    public Direction getDirection() {
        return this.direction;
    }
    
    /**
     * Sets the direction of the snake.
     * Prevents 180-degree turns (e.g., from right to left).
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
        
        this.direction = direction;
    }
    
    /**
     * Gets all segments of the snake.
     *
     * @return A list of all snake segments
     */
    public java.util.List<java.awt.Point> getSegments() {
        return new java.util.ArrayList<>(this.segments);
    }
}