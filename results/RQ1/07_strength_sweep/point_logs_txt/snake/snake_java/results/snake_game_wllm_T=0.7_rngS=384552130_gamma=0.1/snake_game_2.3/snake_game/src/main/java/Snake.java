/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    /** The list of snake segments, where the first element is the head */
    private java.util.List<java.awt.Point> segments;
    
    /** The current direction of the snake's movement */
    private Direction direction;
    
    /** The default size of the snake at the start of the game */
    private static final int INITIAL_SIZE = 3;
    
    /** The default direction of the snake at the start of the game */
    private static final Direction INITIAL_DIRECTION = Direction.RIGHT;

    /**
     * Constructor for the Snake class.
     * Initializes the snake with a default size and direction.
     */
    public Snake() {
        this.segments = new java.util.ArrayList<>();
        this.direction = INITIAL_DIRECTION;
        
        // Initialize the snake with default segments
        initializeDefaultSegments();
    }
    
    /**
     * Initializes the snake with default segments at the center of the map.
     */
    private void initializeDefaultSegments() {
        // Create segments in a straight line (horizontal) starting from the center
        int startX = 10;
        int startY = 10;
        
        for (int i = 0; i < INITIAL_SIZE; i++) {
            segments.add(new java.awt.Point(startX - i, startY));
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward, and the tail follows.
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
                newHead.y -= 1;
                break;
            case DOWN:
                newHead.y += 1;
                break;
            case LEFT:
                newHead.x -= 1;
                break;
            case RIGHT:
                newHead.x += 1;
                break;
        }
        
        // Add new head to the front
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
        
        // Get the position of the tail
        java.awt.Point tail = segments.get(segments.size() - 1);
        
        // Add new segment at the tail position
        segments.add(new java.awt.Point(tail.x, tail.y));
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (e.g., from right to left).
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
     * Gets the head of the snake.
     *
     * @return The head segment of the snake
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
     * @return A copy of the list of snake segments
     */
    public java.util.List<java.awt.Point> getSegments() {
        return new java.util.ArrayList<>(segments);
    }
    
    /**
     * Checks if the snake has collided with itself.
     * Collision occurs when the head touches any part of the body.
     *
     * @return true if collision with self occurred, false otherwise
     */
    public boolean checkSelfCollision() {
        if (segments.size() < 2) {
            return false;
        }
        
        java.awt.Point head = getHead();
        // Skip the head when checking for collision with body
        for (int i = 1; i < segments.size(); i++) {
            if (head.equals(segments.get(i))) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Enum representing possible directions of movement for the snake.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}