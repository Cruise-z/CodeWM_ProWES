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
    
    /** Enum representing the possible directions of movement */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
    
    /**
     * Constructs a new Snake instance with default configuration.
     * Initializes the snake with a default size and position.
     */
    public Snake() {
        this.segments = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        
        // Initialize the snake with default size
        initializeDefaultSnake();
    }
    
    /**
     * Initializes the snake with its default size and position.
     * Creates segments starting from the initial position moving right.
     */
    private void initializeDefaultSnake() {
        segments.clear();
        java.awt.Point head = new java.awt.Point(INITIAL_POSITION.x, INITIAL_POSITION.y);
        segments.add(head);
        
        // Add body segments to the left of the head
        for (int i = 1; i < INITIAL_SIZE; i++) {
            java.awt.Point segment = new java.awt.Point(head.x - i, head.y);
            segments.add(segment);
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
        
        // Remove the tail segment (last element)
        segments.remove(segments.size() - 1);
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     * This is called when the snake eats food.
     */
    public void grow() {
        if (segments.isEmpty()) {
            return;
        }
        
        // Get the tail position
        java.awt.Point tail = segments.get(segments.size() - 1);
        
        // Add new segment at the tail position
        segments.add(tail);
    }
    
    /**
     * Gets the head segment of the snake.
     * 
     * @return The head segment as a Point object
     */
    public java.awt.Point getHead() {
        if (segments.isEmpty()) {
            return null;
        }
        return segments.get(0);
    }
    
    /**
     * Gets the current direction of the snake.
     * 
     * @return The direction of the snake
     */
    public Direction getDirection() {
        return direction;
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
     * @return A list of Point objects representing the snake segments
     */
    public java.util.List<java.awt.Point> getSegments() {
        return new java.util.ArrayList<>(segments);
    }
}