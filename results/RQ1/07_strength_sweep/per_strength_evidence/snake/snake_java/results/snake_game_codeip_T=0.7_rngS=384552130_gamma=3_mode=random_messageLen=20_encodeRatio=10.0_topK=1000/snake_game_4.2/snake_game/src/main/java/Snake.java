/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake parts.
 */
public class Snake {
    /** The body parts of the snake, represented as coordinates */
    private java.util.List<java.awt.Point> body;
    
    /** The direction in which the snake is moving */
    private Direction direction;
    
    /** The initial size of the snake */
    private static final int INITIAL_SIZE = 3;
    
    /** The initial direction of the snake */
    private static final Direction INITIAL_DIRECTION = Direction.RIGHT;

    /**
     * Constructor initializes the snake with default values.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = INITIAL_DIRECTION;
        initializeBody();
    }
    
    /**
     * Initializes the snake's body at the starting position.
     */
    private void initializeBody() {
        // Starting position at the center of the map
        int startX = 10;
        int startY = 10;
        
        // Create initial body segments
        for (int i = 0; i < INITIAL_SIZE; i++) {
            body.add(new java.awt.Point(startX - i, startY));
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
        body.add(0, newHead);
        
        // Remove the tail (last element)
        body.remove(body.size() - 1);
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Get the last segment (tail) of the snake
        java.awt.Point tail = body.get(body.size() - 1);
        
        // Add new segment at the same position as the tail
        body.add(new java.awt.Point(tail.x, tail.y));
    }
    
    /**
     * Gets the head of the snake.
     *
     * @return The head of the snake as a Point object
     */
    public java.awt.Point getHead() {
        if (body.isEmpty()) {
            return null;
        }
        return body.get(0);
    }
    
    /**
     * Changes the direction of the snake, but prevents 180-degree turns.
     *
     * @param direction The new direction for the snake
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
     * Gets the current direction of the snake.
     *
     * @return The current direction of the snake
     */
    public Direction getDirection() {
        return direction;
    }
    
    /**
     * Gets the body parts of the snake.
     *
     * @return A list of Points representing the snake's body parts
     */
    public java.util.List<java.awt.Point> getBody() {
        return new java.util.ArrayList<>(body);
    }
    
    /**
     * Checks if the snake collides with itself.
     *
     * @return true if the snake collides with itself, false otherwise
     */
    public boolean collidesWithSelf() {
        if (body.size() < 2) {
            return false;
        }
        
        java.awt.Point head = getHead();
        // Check if head collides with any body segment except the head itself
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        return false;
    }
}