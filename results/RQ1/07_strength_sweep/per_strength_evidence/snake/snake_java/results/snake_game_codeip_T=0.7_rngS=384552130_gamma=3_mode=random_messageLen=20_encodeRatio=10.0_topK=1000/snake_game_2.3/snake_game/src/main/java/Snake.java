/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake parts.
 */
public class Snake {
    /** The body parts of the snake */
    private java.util.List<java.awt.Point> body;
    
    /** The direction in which the snake is moving */
    private Direction direction;
    
    /** The initial length of the snake */
    private static final int INITIAL_LENGTH = 3;
    
    /** The initial position of the snake's head */
    private static final java.awt.Point INITIAL_HEAD_POSITION = new java.awt.Point(10, 10);
    
    /**
     * Enum representing the possible directions the snake can move.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
    
    /**
     * Default constructor for Snake class.
     * Initializes the snake with default values.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        initialize();
    }
    
    /**
     * Initializes the snake with its initial body parts and position.
     */
    public void initialize() {
        body.clear();
        java.awt.Point head = new java.awt.Point(INITIAL_HEAD_POSITION);
        body.add(head);
        
        // Add initial body parts
        for (int i = 1; i < INITIAL_LENGTH; i++) {
            body.add(new java.awt.Point(head.x - i, head.y));
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward, and the tail follows.
     */
    public void move() {
        if (body.isEmpty()) {
            return;
        }
        
        // Get the current head position
        java.awt.Point head = body.get(0);
        java.awt.Point newHead = new java.awt.Point(head);
        
        // Move head according to direction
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
        
        // Add new head position
        body.add(0, newHead);
        
        // Remove the tail (last element)
        body.remove(body.size() - 1);
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        if (body.isEmpty()) {
            return;
        }
        
        // Get the position of the tail
        java.awt.Point tail = body.get(body.size() - 1);
        // Add new segment at the tail position
        body.add(new java.awt.Point(tail));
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
     * Gets the current direction of the snake.
     *
     * @return the direction of the snake
     */
    public Direction getDirection() {
        return direction;
    }
    
    /**
     * Sets the direction of the snake.
     *
     * @param direction the new direction for the snake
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
     * Gets the full body of the snake.
     *
     * @return the list of body segments
     */
    public java.util.List<java.awt.Point> getBody() {
        return new java.util.ArrayList<>(body);
    }
}