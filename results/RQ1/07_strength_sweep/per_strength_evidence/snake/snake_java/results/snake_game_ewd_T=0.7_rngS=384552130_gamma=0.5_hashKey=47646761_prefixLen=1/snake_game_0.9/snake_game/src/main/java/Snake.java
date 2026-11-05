/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and collision detection.
 */
public class Snake {
    // Default snake initial position
    private static final int INITIAL_X = 10;
    private static final int INITIAL_Y = 10;
    
    // Snake body segments represented as positions
    private Position head;
    private java.util.List<Position> body;
    
    // Direction of movement
    private Direction direction;
    
    /**
     * Constructor initializes the snake with default position and direction.
     */
    public Snake() {
        this.head = new Position(INITIAL_X, INITIAL_Y);
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
    }
    
    /**
     * Initializes the snake with starting position and body.
     */
    public void initialize() {
        // Reset snake to initial state
        this.head = new Position(INITIAL_X, INITIAL_Y);
        this.body.clear();
        this.direction = Direction.RIGHT;
    }
    
    /**
     * Moves the snake in its current direction.
     * The head moves, and the body follows.
     */
    public void move() {
        // Save current head position for body movement
        Position newHead = new Position(head.x, head.y);
        
        // Update head position based on direction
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
        
        // Add new head position to body
        body.add(0, head);
        
        // Update head position
        head = newHead;
        
        // Remove last body segment if snake hasn't grown
        if (body.size() > 0) {
            body.remove(body.size() - 1);
        }
    }
    
    /**
     * Makes the snake grow by adding a new segment at the tail.
     */
    public void grow() {
        // If snake has no body segments, add one at the head's previous position
        if (body.isEmpty()) {
            body.add(new Position(head.x, head.y));
        } else {
            // Add new segment at the end of the body
            Position tail = body.get(body.size() - 1);
            body.add(new Position(tail.x, tail.y));
        }
    }
    
    /**
     * Checks if the snake collides with itself.
     *
     * @return true if snake collides with itself, false otherwise
     */
    public boolean checkSelfCollision() {
        // Check if head collides with any body segment
        for (Position segment : body) {
            if (head.equals(segment)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Gets the current head position of the snake.
     *
     * @return the head position
     */
    public Position getHeadPosition() {
        return head;
    }
    
    /**
     * Sets the direction of the snake movement.
     *
     * @param direction the new direction
     */
    public void setDirection(Direction direction) {
        // Prevent 180-degree turns
        if ((this.direction == Direction.UP && direction != Direction.DOWN) ||
            (this.direction == Direction.DOWN && direction != Direction.UP) ||
            (this.direction == Direction.LEFT && direction != Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && direction != Direction.LEFT)) {
            this.direction = direction;
        }
    }
    
    /**
     * Represents a position in the game grid.
     */
    public static class Position {
        public final int x;
        public final int y;
        
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Position position = (Position) obj;
            return x == position.x && y == position.y;
        }
        
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
    
    /**
     * Enum representing directions of movement.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}