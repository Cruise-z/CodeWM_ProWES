/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    /** The list of snake segments representing the snake's body */
    private java.util.List<java.awt.Point> segments;
    
    /** The direction in which the snake is currently moving */
    private Direction direction;
    
    /** The initial length of the snake */
    private static final int INITIAL_LENGTH = 3;
    
    /** The default movement speed of the snake */
    private static final int MOVE_SPEED = 1;
    
    /**
     * Enum representing the possible directions the snake can move.
     */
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
        
        // Initialize the snake with default position at (10, 10) and initial length
        initializeDefaultPosition();
    }
    
    /**
     * Initializes the snake with its default position.
     * The snake starts at position (10, 10) facing right.
     */
    private void initializeDefaultPosition() {
        int startX = 10;
        int startY = 10;
        
        // Create segments for the initial snake body
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            this.segments.add(new java.awt.Point(startX - i, startY));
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
                newHead.translate(0, -MOVE_SPEED);
                break;
            case DOWN:
                newHead.translate(0, MOVE_SPEED);
                break;
            case LEFT:
                newHead.translate(-MOVE_SPEED, 0);
                break;
            case RIGHT:
                newHead.translate(MOVE_SPEED, 0);
                break;
        }
        
        // Add the new head position to the front
        this.segments.add(0, newHead);
        
        // Remove the tail segment (last element)
        this.segments.remove(this.segments.size() - 1);
    }
    
    /**
     * Grows the snake by adding a new segment at the tail.
     * This is called when the snake eats food.
     */
    public void grow() {
        if (this.segments.isEmpty()) {
            return;
        }
        
        // Get the tail position
        java.awt.Point tail = this.segments.get(this.segments.size() - 1);
        
        // Add a new segment at the tail position
        this.segments.add(new java.awt.Point(tail.x, tail.y));
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (e.g., from right to left).
     *
     * @param direction The new direction to set
     */
    public void changeDirection(Direction direction) {
        // Prevent 180-degree turns
        if ((this.direction == Direction.UP && direction != Direction.DOWN) ||
            (this.direction == Direction.DOWN && direction != Direction.UP) ||
            (this.direction == Direction.LEFT && direction != Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && direction != Direction.LEFT)) {
            this.direction = direction;
        }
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
     * @return The current direction
     */
    public Direction getDirection() {
        return this.direction;
    }
    
    /**
     * Gets the list of all snake segments.
     *
     * @return A copy of the segments list
     */
    public java.util.List<java.awt.Point> getSegments() {
        return new java.util.ArrayList<>(this.segments);
    }
}