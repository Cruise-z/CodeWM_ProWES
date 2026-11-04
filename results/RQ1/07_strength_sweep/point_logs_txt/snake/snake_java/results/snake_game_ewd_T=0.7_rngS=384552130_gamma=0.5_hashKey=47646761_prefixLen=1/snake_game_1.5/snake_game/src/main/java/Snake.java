/**
 * Snake represents the player-controlled entity in the game.
 * It handles movement, growth, and provides access to the snake's head position.
 */
public class Snake {
    // Default initial position of the snake head
    private static final int INITIAL_X = 10;
    private static final int INITIAL_Y = 10;
    
    // Current position of the snake head
    private Position head;
    
    // Direction of snake movement (initially right)
    private Direction direction;
    
    /**
     * Constructor initializes the snake with a default position and direction.
     */
    public Snake() {
        this.head = new Position(INITIAL_X, INITIAL_Y);
        this.direction = Direction.RIGHT;
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves, and the tail follows (in a simple implementation).
     */
    public void move() {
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
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     * In a simplified implementation, we just mark that the snake has grown.
     */
    public void grow() {
        // In a more complex implementation, this would add a new segment to the body
        // For now, we'll just indicate the snake has grown
    }
    
    /**
     * Gets the current head position of the snake.
     *
     * @return Position object representing the snake's head coordinates
     */
    public Position getHead() {
        return head;
    }
    
    /**
     * Sets the direction of the snake movement.
     * Prevents 180-degree turns (e.g., from right to left).
     *
     * @param direction New direction to set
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
     * Enum representing possible directions for snake movement.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
    
    /**
     * Inner class representing a coordinate position on the game map.
     */
    public static class Position {
        public int x;
        public int y;
        
        /**
         * Constructor for Position.
         *
         * @param x X-coordinate
         * @param y Y-coordinate
         */
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        /**
         * Checks equality with another Position object.
         *
         * @param other Object to compare with
         * @return true if both x and y coordinates match
         */
        @Override
        public boolean equals(Object other) {
            if (this == other) return true;
            if (other == null || getClass() != other.getClass()) return false;
            
            Position position = (Position) other;
            return x == position.x && y == position.y;
        }
        
        /**
         * Generates hash code based on x and y coordinates.
         *
         * @return Hash code value
         */
        @Override
        public int hashCode() {
            int result = x;
            result = 31 * result + y;
            return result;
        }
    }
}