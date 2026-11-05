/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides information about the snake's state.
 */
public class Snake {
    // Default initial position of the snake
    private static final int INITIAL_X = 10;
    private static final int INITIAL_Y = 10;
    
    // Current position of the snake's head
    private Position headPosition;
    
    // Body segments of the snake (excluding head)
    private java.util.List<Position> body;
    
    // Direction of snake movement
    private Direction direction;
    
    /**
     * Constructor for Snake class.
     * Initializes the snake with default values.
     */
    public Snake() {
        this.headPosition = new Position(INITIAL_X, INITIAL_Y);
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward, and the tail follows.
     */
    public void move() {
        // Save current head position for body movement
        Position oldHead = new Position(headPosition.x, headPosition.y);
        
        // Move head according to direction
        switch (direction) {
            case UP:
                headPosition.y--;
                break;
            case DOWN:
                headPosition.y++;
                break;
            case LEFT:
                headPosition.x--;
                break;
            case RIGHT:
                headPosition.x++;
                break;
        }
        
        // Move body segments
        if (!body.isEmpty()) {
            // Shift all body segments to previous position
            for (int i = body.size() - 1; i > 0; i--) {
                body.set(i, new Position(body.get(i - 1).x, body.get(i - 1).y));
            }
            // Move first body segment to old head position
            body.set(0, oldHead);
        }
    }
    
    /**
     * Grows the snake by adding a new segment at the tail.
     */
    public void grow() {
        // If snake has no body yet, add first segment
        if (body.isEmpty()) {
            // Add segment at the position where the head was before moving
            body.add(new Position(headPosition.x, headPosition.y));
        } else {
            // Add segment at the position of the last body segment
            Position tail = body.get(body.size() - 1);
            body.add(new Position(tail.x, tail.y));
        }
    }
    
    /**
     * Gets the current position of the snake's head.
     *
     * @return Position object representing the head position
     */
    public Position getHeadPosition() {
        return headPosition;
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (e.g., from right to left).
     *
     * @param direction New direction for the snake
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
     * Checks if the snake collides with itself.
     *
     * @return true if snake collides with itself, false otherwise
     */
    public boolean collidesWithSelf() {
        // Check if head collides with any body segment
        for (Position segment : body) {
            if (headPosition.equals(segment)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Inner class representing a position in the game grid.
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
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Position position = (Position) obj;
            return x == position.x && y == position.y;
        }
        
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
    
    /**
     * Enum representing possible directions of movement.
     */
    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}