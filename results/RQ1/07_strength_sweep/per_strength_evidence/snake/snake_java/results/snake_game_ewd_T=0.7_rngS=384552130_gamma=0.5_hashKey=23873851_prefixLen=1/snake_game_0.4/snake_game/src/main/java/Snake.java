/**
 * Snake represents the player-controlled entity in the game.
 * It handles movement, growth, and provides access to its body segments.
 */
public class Snake {
    // Default snake length
    private static final int INITIAL_LENGTH = 3;
    
    // Snake body segments represented as coordinates
    private final java.util.List<java.awt.Point> body;
    
    // Current direction of movement
    private Direction direction;
    
    /**
     * Constructs a new Snake with an initial body and direction.
     * The snake starts at the center of the map facing right.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        
        // Initialize snake body at center (will be set by Game class)
        // For now, create initial segments
        java.awt.Point center = new java.awt.Point(10, 10); // Assuming map center
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body.add(new java.awt.Point(center.x - i, center.y));
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail drops off.
     */
    public void move() {
        if (body.isEmpty()) {
            return;
        }
        
        // Get current head position
        java.awt.Point head = body.get(0);
        java.awt.Point newHead = new java.awt.Point(head.x, head.y);
        
        // Move head according to direction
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
        
        // Add new head
        body.add(0, newHead);
        
        // Remove tail
        body.remove(body.size() - 1);
    }
    
    /**
     * Increases the snake's size by adding a new segment at the tail.
     */
    public void grow() {
        // Get the last segment (tail)
        java.awt.Point tail = body.get(body.size() - 1);
        
        // Add new segment at the same position as tail
        body.add(new java.awt.Point(tail.x, tail.y));
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (e.g., from UP to DOWN).
     *
     * @param direction the new direction to move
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
     * Gets the current head position of the snake.
     *
     * @return the head position as a Point
     */
    public java.awt.Point getHead() {
        if (body.isEmpty()) {
            return null;
        }
        return body.get(0);
    }
    
    /**
     * Gets the entire body of the snake.
     *
     * @return a copy of the body segments
     */
    public java.util.List<java.awt.Point> getBody() {
        return new java.util.ArrayList<>(body);
    }
    
    /**
     * Enum representing possible directions for snake movement.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}