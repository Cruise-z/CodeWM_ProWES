/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake parts.
 */
public class Snake {
    /** The list of snake parts (head and body segments) */
    private java.util.List<java.awt.Point> snakeParts;
    
    /** The current direction of the snake's movement */
    private Direction direction;
    
    /** The default size of the snake at the start of the game */
    private static final int INITIAL_SIZE = 3;
    
    /** The initial direction of the snake */
    private static final Direction INITIAL_DIRECTION = Direction.RIGHT;

    /**
     * Constructor for the Snake class.
     * Initializes the snake with a default size and position.
     */
    public Snake() {
        this.snakeParts = new java.util.ArrayList<>();
        this.direction = INITIAL_DIRECTION;
        
        // Initialize snake at the center of the map
        int startX = 10;
        int startY = 10;
        
        // Create initial snake body (head + two segments)
        for (int i = 0; i < INITIAL_SIZE; i++) {
            snakeParts.add(new java.awt.Point(startX - i, startY));
        }
    }
    
    /**
     * Moves the snake in its current direction.
     * The head moves forward, and the tail segment is removed.
     */
    public void move() {
        if (snakeParts.isEmpty()) {
            return;
        }
        
        // Get the current head position
        java.awt.Point head = snakeParts.get(0);
        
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
        snakeParts.add(0, newHead);
        
        // Remove the last segment (tail)
        snakeParts.remove(snakeParts.size() - 1);
    }
    
    /**
     * Grows the snake by adding a new segment at the tail.
     */
    public void grow() {
        if (snakeParts.isEmpty()) {
            return;
        }
        
        // Get the current tail position
        java.awt.Point tail = snakeParts.get(snakeParts.size() - 1);
        
        // Add a new segment at the tail position
        snakeParts.add(tail);
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (can't reverse directly).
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
     * Gets the head of the snake.
     *
     * @return The head position as a Point
     */
    public java.awt.Point getHead() {
        if (snakeParts.isEmpty()) {
            return null;
        }
        return snakeParts.get(0);
    }
    
    /**
     * Gets the entire snake body.
     *
     * @return A list of Points representing the snake parts
     */
    public java.util.List<java.awt.Point> getBody() {
        return new java.util.ArrayList<>(snakeParts);
    }
    
    /**
     * Checks if the snake has collided with itself.
     *
     * @return true if the snake collides with itself, false otherwise
     */
    public boolean checkSelfCollision() {
        if (snakeParts.isEmpty()) {
            return false;
        }
        
        java.awt.Point head = getHead();
        
        // Check if head collides with any body segment
        for (int i = 1; i < snakeParts.size(); i++) {
            if (head.equals(snakeParts.get(i))) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Enum representing the possible directions the snake can move.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}