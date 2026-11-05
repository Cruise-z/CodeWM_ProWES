/**
 * Snake represents the player-controlled entity in the game.
 * It handles movement, growth, and provides information about its position.
 */
public class Snake {
    // Default initial position of the snake's head
    private static final int INITIAL_X = 10;
    private static final int INITIAL_Y = 10;
    
    // Current position of the snake's head
    private Position headPosition;
    
    // Direction the snake is currently moving
    private Direction direction;
    
    /**
     * Constructor initializes the snake with a default position and direction.
     */
    public Snake() {
        this.headPosition = new Position(INITIAL_X, INITIAL_Y);
        this.direction = Direction.RIGHT;
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves, and the tail follows (in a real implementation,
     * this would involve managing the body segments).
     */
    public void move() {
        switch (direction) {
            case UP:
                headPosition = new Position(headPosition.x, headPosition.y - 1);
                break;
            case DOWN:
                headPosition = new Position(headPosition.x, headPosition.y + 1);
                break;
            case LEFT:
                headPosition = new Position(headPosition.x - 1, headPosition.y);
                break;
            case RIGHT:
                headPosition = new Position(headPosition.x + 1, headPosition.y);
                break;
        }
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     * In a more complex implementation, this would manage the full body.
     */
    public void grow() {
        // For simplicity, we're just keeping track of the head position
        // In a full implementation, this would add a new segment to the body
    }
    
    /**
     * Gets the current position of the snake's head.
     *
     * @return Position object representing the head's location
     */
    public Position getHeadPosition() {
        return headPosition;
    }
    
    /**
     * Sets the direction the snake should move next.
     *
     * @param direction The new direction to set
     */
    public void setDirection(Direction direction) {
        this.direction = direction;
    }
    
    /**
     * Represents the possible movement directions for the snake.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
    
    /**
     * Simple class to represent a position on the game map.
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
            return 31 * x + y;
        }
    }
}