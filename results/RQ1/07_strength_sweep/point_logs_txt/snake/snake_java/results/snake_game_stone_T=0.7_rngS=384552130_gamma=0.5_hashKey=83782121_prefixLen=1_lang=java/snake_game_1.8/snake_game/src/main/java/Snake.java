/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake parts.
 */
public class Snake {
    // Default snake initial position (head at center)
    private static final int INITIAL_X = 10;
    private static final int INITIAL_Y = 10;
    
    // Snake body parts (represented as coordinates)
    private java.util.List<java.awt.Point> body;
    
    // Current direction of movement
    private Direction direction;
    
    /**
     * Constructor initializes the snake with default position and direction.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        
        // Initialize snake body with one segment (the head)
        this.body.add(new java.awt.Point(INITIAL_X, INITIAL_Y));
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward, and the tail follows.
     */
    public void move() {
        if (body.isEmpty()) {
            return;
        }
        
        // Get current head position
        java.awt.Point head = body.get(0);
        java.awt.Point newHead = new java.awt.Point(head.x, head.y);
        
        // Calculate new head position based on direction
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
        
        // Add new head position to beginning of body
        body.add(0, newHead);
        
        // Remove tail (last element)
        body.remove(body.size() - 1);
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        if (body.isEmpty()) {
            return;
        }
        
        // Get the tail position
        java.awt.Point tail = body.get(body.size() - 1);
        
        // Add new segment at tail position
        body.add(new java.awt.Point(tail.x, tail.y));
    }
    
    /**
     * Gets the head of the snake.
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
     * Sets the direction of the snake's movement.
     *
     * @param direction the new direction to set
     */
    public void setDirection(Direction direction) {
        // Prevent 180-degree turns (can't go opposite direction)
        if ((this.direction == Direction.UP && direction != Direction.DOWN) ||
            (this.direction == Direction.DOWN && direction != Direction.UP) ||
            (this.direction == Direction.LEFT && direction != Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && direction != Direction.LEFT)) {
            this.direction = direction;
        }
    }
    
    /**
     * Gets the current direction of the snake.
     *
     * @return the current direction
     */
    public Direction getDirection() {
        return this.direction;
    }
    
    /**
     * Gets the entire body of the snake.
     *
     * @return list of points representing the snake body
     */
    public java.util.List<java.awt.Point> getBody() {
        return new java.util.ArrayList<>(this.body);
    }
    
    /**
     * Enum representing possible directions for snake movement.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}