/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    /** The list of snake segments representing the snake's body */
    private java.util.List<java.awt.Point> segments;
    
    /** The current direction of the snake's movement */
    private Direction direction;
    
    /** The default initial length of the snake */
    private static final int INITIAL_LENGTH = 3;
    
    /** The default initial position of the snake's head */
    private static final java.awt.Point INITIAL_POSITION = new java.awt.Point(10, 10);
    
    /** Enum representing possible directions of movement */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
    
    /**
     * Constructor for the Snake class.
     * Initializes the snake with a default position and direction.
     */
    public Snake() {
        this.segments = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        
        // Initialize the snake with default length
        initializeSnake();
    }
    
    /**
     * Initializes the snake with its initial segments.
     * The snake starts with a fixed length and positioned at the initial location.
     */
    private void initializeSnake() {
        // Clear existing segments
        segments.clear();
        
        // Add initial segments to form the snake
        for (int i = 0; i < INITIAL_LENGTH; i++) {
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
        
        // Get the current tail position
        java.awt.Point tail = segments.get(segments.size() - 1);
        
        // Add a new segment at the tail position
        segments.add(new java.awt.Point(tail.x, tail.y));
    }
    
    /**
     * Changes the direction of the snake movement.
     * Prevents 180-degree turns (e.g., can't turn left immediately after turning right).
     *
     * @param direction The new direction to set
     */
    public void changeDirection(Direction direction) {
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
     * Gets the head segment of the snake.
     * The head is the first segment in the list.
     *
     * @return The Point representing the head position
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
     * @return A list of Points representing all snake segments
     */
    public java.util.List<java.awt.Point> getSegments() {
        return new java.util.ArrayList<>(segments);
    }
    
    /**
     * Checks if the snake has collided with itself.
     * Collision occurs if the head touches any part of the body.
     *
     * @return true if collision occurred, false otherwise
     */
    public boolean checkSelfCollision() {
        if (segments.isEmpty()) {
            return false;
        }
        
        java.awt.Point head = segments.get(0);
        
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
     * This includes re-initializing segments and direction.
     */
    public void reset() {
        initializeSnake();
        this.direction = Direction.RIGHT;
    }
}