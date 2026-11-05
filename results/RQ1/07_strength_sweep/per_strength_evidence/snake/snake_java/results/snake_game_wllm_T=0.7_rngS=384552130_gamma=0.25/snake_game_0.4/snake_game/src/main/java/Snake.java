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
    
    /** The initial length of the snake */
    private static final int INITIAL_LENGTH = 3;
    
    /**
     * Default constructor for Snake class.
     * Initializes the snake with default values.
     */
    public Snake() {
        this.head = new Position(0, 0);
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        
        // Initialize body segments
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body.add(new Position(0 - i, 0));
        }
    }
    
    /**
     * Moves the snake in its current direction.
     * Updates the head position and shifts body segments.
     */
    public void move() {
        // Calculate new head position based on direction
        Position newHead = new Position(head.x, head.y);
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
        
        // Shift body segments
        for (int i = body.size() - 1; i > 0; i--) {
            body.set(i, body.get(i - 1));
        }
        
        // Update head position
        body.set(0, head);
        head = newHead;
    }
    
    /**
     * Makes the snake grow by adding a new segment at the tail.
     */
    public void grow() {
        // Add new segment at the tail position
        Position tail = body.get(body.size() - 1);
        body.add(tail);
    }
    
    /**
     * Sets the initial position of the snake at the center of the map.
     * 
     * @param map The game map to determine center position
     */
    public void setInitialPosition(Map map) {
        int centerX = map.getWidth() / 2;
        int centerY = map.getHeight() / 2;
        
        // Reset head position
        head = new Position(centerX, centerY);
        
        // Reset body segments
        body.clear();
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body.add(new Position(centerX - i, centerY));
        }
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
     * Gets the current body segments of the snake.
     * 
     * @return The list of body segments
     */
    public java.util.List<Position> getBody() {
        return body;
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns.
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
     * Checks if the snake has collided with itself.
     * 
     * @return true if collision with self occurs, false otherwise
     */
    public boolean checkSelfCollision() {
        // Check if head collides with any body segment
        for (int i = 0; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        return false;
    }
}