/**
 * Snake represents the player-controlled entity in the game.
 * It handles movement, growth, and provides access to its head position.
 */
public class Snake {
    // Default initial size of the snake
    private static final int INITIAL_SIZE = 3;
    
    // The snake's body segments represented as a list of positions
    private java.util.List<java.awt.Point> body;
    
    // Current direction of the snake's movement
    private Direction direction;
    
    /**
     * Constructor initializes the snake with a default size and position.
     * The snake starts at the center of the map, facing right.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        
        // Initialize the snake body with default size
        int startX = 10;
        int startY = 10;
        for (int i = 0; i < INITIAL_SIZE; i++) {
            body.add(new java.awt.Point(startX - i, startY));
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        if (body.isEmpty()) {
            return;
        }
        
        // Get the current head position
        java.awt.Point head = body.get(0);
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
        
        // Add new head position to front of body
        body.add(0, newHead);
        
        // Remove the tail segment (last element)
        body.remove(body.size() - 1);
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        if (body.isEmpty()) {
            return;
        }
        
        // Get the current tail position
        java.awt.Point tail = body.get(body.size() - 1);
        
        // Add new segment at the tail position
        body.add(new java.awt.Point(tail.x, tail.y));
    }
    
    /**
     * Gets the current head position of the snake.
     *
     * @return The head position as a Point object
     */
    public java.awt.Point getHead() {
        if (body.isEmpty()) {
            return null;
        }
        return body.get(0);
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (can't reverse direction directly).
     *
     * @param direction New direction to set
     */
    public void setDirection(Direction direction) {
        // Prevent 180-degree turn
        if ((this.direction == Direction.UP && direction == Direction.DOWN) ||
            (this.direction == Direction.DOWN && direction == Direction.UP) ||
            (this.direction == Direction.LEFT && direction == Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && direction == Direction.LEFT)) {
            return;
        }
        
        this.direction = direction;
    }
    
    /**
     * Gets the current direction of the snake.
     *
     * @return The current direction
     */
    public Direction getDirection() {
        return direction;
    }
    
    /**
     * Gets the entire body of the snake.
     *
     * @return A copy of the body list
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