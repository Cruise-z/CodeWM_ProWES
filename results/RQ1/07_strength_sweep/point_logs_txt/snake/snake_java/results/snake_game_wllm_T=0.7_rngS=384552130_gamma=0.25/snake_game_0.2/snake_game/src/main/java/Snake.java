/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and position tracking.
 */
public class Snake {
    /** The head of the snake */
    private Position head;
    
    /** The body segments of the snake */
    private java.util.List<Position> body;
    
    /** The direction the snake is currently moving */
    private Direction direction;
    
    /** The initial position of the snake */
    private Position initialPosition;
    
    /**
     * Default constructor for Snake class.
     * Initializes the snake with default values.
     */
    public Snake() {
        this.head = new Position(0, 0);
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        this.initialPosition = new Position(0, 0);
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves, and the body follows the head's previous position.
     */
    public void move() {
        // Save the current head position to become the new body segment
        body.add(0, new Position(head.x, head.y));
        
        // Move the head in the current direction
        switch (direction) {
            case UP:
                head.y -= 1;
                break;
            case DOWN:
                head.y += 1;
                break;
            case LEFT:
                head.x -= 1;
                break;
            case RIGHT:
                head.x += 1;
                break;
        }
        
        // Remove the last body segment if the snake hasn't grown
        if (body.size() > 0) {
            body.remove(body.size() - 1);
        }
    }
    
    /**
     * Makes the snake grow by adding a new segment at the tail.
     */
    public void grow() {
        // Add a new segment at the tail position
        if (body.isEmpty()) {
            // If no body segments exist, add segment behind the head
            body.add(new Position(head.x, head.y));
        } else {
            // Add segment at the end of the body
            Position tail = body.get(body.size() - 1);
            body.add(new Position(tail.x, tail.y));
        }
    }
    
    /**
     * Sets the initial position of the snake.
     * 
     * @param map The game map to determine the initial position
     */
    public void setInitialPosition(Map map) {
        // Set initial position at center of map
        int centerX = map.getWidth() / 2;
        int centerY = map.getHeight() / 2;
        head = new Position(centerX, centerY);
        initialPosition = new Position(centerX, centerY);
        body.clear();
    }
    
    /**
     * Gets the current head position of the snake.
     * 
     * @return The head position
     */
    public Position getHead() {
        return head;
    }
    
    /**
     * Gets the body segments of the snake.
     * 
     * @return The list of body segments
     */
    public java.util.List<Position> getBody() {
        return body;
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (e.g., from right to left).
     * 
     * @param direction The new direction to move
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
     * Resets the snake to its initial state.
     */
    public void reset() {
        head = new Position(initialPosition.x, initialPosition.y);
        body.clear();
        direction = Direction.RIGHT;
    }
}