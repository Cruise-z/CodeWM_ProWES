/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and position tracking.
 */
public class Snake {
    // Default snake initial position
    private static final int INITIAL_X = 10;
    private static final int INITIAL_Y = 10;
    
    // Snake body segments represented as coordinates
    private java.util.List<java.awt.Point> body;
    
    // Current direction of the snake movement
    private Direction direction;
    
    /**
     * Constructor initializes the snake with a default position and direction.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.body.add(new java.awt.Point(INITIAL_X, INITIAL_Y));
        this.direction = Direction.RIGHT;
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // Get current head position
        java.awt.Point head = body.get(0);
        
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
        
        // Add new head position to the beginning of the body
        body.add(0, newHead);
        
        // Remove the last segment (tail) to simulate movement
        body.remove(body.size() - 1);
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Get the current tail position
        java.awt.Point tail = body.get(body.size() - 1);
        
        // Add a new segment at the tail position
        body.add(new java.awt.Point(tail.x, tail.y));
    }
    
    /**
     * Gets the head position of the snake.
     *
     * @return Point representing the head position
     */
    public java.awt.Point getHead() {
        return body.get(0);
    }
    
    /**
     * Sets the direction of the snake movement.
     *
     * @param direction the new direction to set
     */
    public void setDirection(Direction direction) {
        this.direction = direction;
    }
    
    /**
     * Gets the current direction of the snake.
     *
     * @return the current direction
     */
    public Direction getDirection() {
        return direction;
    }
    
    /**
     * Gets the full body of the snake.
     *
     * @return List of Points representing the snake body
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