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
     * The head moves and the body follows.
     */
    public void move() {
        // Store current head position
        Position oldHead = new Position(head.x, head.y);
        
        // Move head based on direction
        switch (direction) {
            case UP:
                head.y--;
                break;
            case DOWN:
                head.y++;
                break;
            case LEFT:
                head.x--;
                break;
            case RIGHT:
                head.x++;
                break;
        }
        
        // Add old head position to body
        body.add(oldHead);
        
        // Remove tail if no growth occurred
        if (body.size() > 0) {
            body.remove(0);
        }
    }
    
    /**
     * Makes the snake grow by adding a new segment at the tail.
     */
    public void grow() {
        // If body is empty, add a segment after the head
        if (body.isEmpty()) {
            // Add a segment behind the head
            Position tail = new Position(head.x, head.y);
            body.add(tail);
        } else {
            // Add a segment at the end of the body
            Position lastSegment = body.get(body.size() - 1);
            body.add(new Position(lastSegment.x, lastSegment.y));
        }
    }
    
    /**
     * Checks if the snake collides with itself.
     *
     * @return true if collision detected, false otherwise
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
     * Inner class representing a position on the game map.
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
     * Enum representing possible directions for snake movement.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}