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
    
    /** Enum representing possible directions of snake movement */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
    
    /**
     * Default constructor for the Snake class.
     * Initializes the snake with a default size and position.
     */
    public Snake() {
        this.segments = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        
        // Initialize snake with default size
        initializeSnake();
    }
    
    /**
     * Initializes the snake with default segments.
     */
    private void initializeSnake() {
        // Clear existing segments
        segments.clear();
        
        // Create initial segments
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
        
        // Remove the tail segment to maintain size
        segments.remove(segments.size() - 1);
    }
    
    /**
     * Grows the snake by adding a new segment at the tail.
     * This is called when the snake eats food.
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
     * Prevents 180-degree turns (e.g., from right to left).
     *
     * @param newDirection the new direction to set
     */
    public void changeDirection(Direction newDirection) {
        // Prevent 180-degree turns
        if ((newDirection == Direction.UP && direction != Direction.DOWN) ||
            (newDirection == Direction.DOWN && direction != Direction.UP) ||
            (newDirection == Direction.LEFT && direction != Direction.RIGHT) ||
            (newDirection == Direction.RIGHT && direction != Direction.LEFT)) {
            this.direction = newDirection;
        }
    }
    
    /**
     * Gets the head segment of the snake.
     *
     * @return the head segment as a Point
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
     * @return a list of all snake segments
     */
    public java.util.List<java.awt.Point> getSegments() {
        return new java.util.ArrayList<>(segments);
    }
    
    /**
     * Checks if the snake has collided with itself.
     *
     * @return true if the snake has collided with itself, false otherwise
     */
    public boolean checkSelfCollision() {
        if (segments.isEmpty()) {
            return false;
        }
        
        java.awt.Point head = getHead();
        
        // Check if head collides with any body segment (excluding head itself)
        for (int i = 1; i < segments.size(); i++) {
            if (head.equals(segments.get(i))) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Resets the snake to its initial state.
     */
    public void reset() {
        initializeSnake();
        this.direction = Direction.RIGHT;
    }
}