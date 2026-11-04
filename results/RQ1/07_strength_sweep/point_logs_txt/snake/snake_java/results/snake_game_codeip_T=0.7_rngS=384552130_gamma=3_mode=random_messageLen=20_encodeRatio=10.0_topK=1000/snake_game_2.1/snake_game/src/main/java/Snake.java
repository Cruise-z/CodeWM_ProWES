/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides information about its position.
 */
public class Snake {
    // Default initial position of the snake head
    private static final int DEFAULT_HEAD_X = 10;
    private static final int DEFAULT_HEAD_Y = 10;
    
    // Snake body segments (represented as positions)
    private java.util.List<java.awt.Point> body;
    
    // Direction of snake movement (default is right)
    private Direction direction;
    
    /**
     * Constructor for Snake class.
     * Initializes the snake with a default position and direction.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.body.add(new java.awt.Point(DEFAULT_HEAD_X, DEFAULT_HEAD_Y));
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
        body.add(0, newHead);
        
        // Remove tail (last segment)
        body.remove(body.size() - 1);
    }
    
    /**
     * Grows the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Get the current tail position
        java.awt.Point tail = body.get(body.size() - 1);
        
        // Add new segment at the tail position
        body.add(new java.awt.Point(tail.x, tail.y));
    }
    
    /**
     * Gets the position of the snake's head.
     *
     * @return Point representing the head position
     */
    public java.awt.Point getHeadPosition() {
        return body.get(0);
    }
    
    /**
     * Sets the direction of the snake.
     *
     * @param direction the new direction for the snake
     */
    public void setDirection(Direction direction) {
        this.direction = direction;
    }
    
    /**
     * Gets the current direction of the snake.
     *
     * @return Direction enum representing current direction
     */
    public Direction getDirection() {
        return direction;
    }
    
    /**
     * Gets the entire body of the snake.
     *
     * @return List of Points representing the snake body
     */
    public java.util.List<java.awt.Point> getBody() {
        return new java.util.ArrayList<>(body);
    }
    
    /**
     * Enum representing the possible directions the snake can move.
     */
    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}