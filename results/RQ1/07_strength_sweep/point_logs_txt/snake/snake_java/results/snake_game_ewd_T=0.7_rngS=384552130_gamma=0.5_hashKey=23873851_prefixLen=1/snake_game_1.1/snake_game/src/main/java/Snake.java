/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and position tracking.
 */
public class Snake {
    /** The current position of the snake's head */
    private Position headPosition;
    
    /** The body segments of the snake */
    private java.util.List<Position> body;
    
    /** The direction in which the snake is moving */
    private Direction direction;
    
    /** The initial length of the snake */
    private static final int INITIAL_LENGTH = 3;
    
    /**
     * Default constructor for the Snake class.
     * Initializes the snake with a default position and direction.
     */
    public Snake() {
        this.headPosition = new Position(10, 10);
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        
        // Initialize the body segments
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body.add(new Position(10 - i, 10));
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * Updates the head position and shifts the body segments.
     */
    public void move() {
        // Calculate new head position based on direction
        Position newHead = new Position(headPosition.x, headPosition.y);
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
        
        // Update head position
        headPosition = newHead;
        
        // Shift body segments
        for (int i = body.size() - 1; i > 0; i--) {
            body.set(i, new Position(body.get(i - 1).x, body.get(i - 1).y));
        }
        
        // Update first body segment to new head position
        if (!body.isEmpty()) {
            body.set(0, new Position(headPosition.x, headPosition.y));
        }
    }
    
    /**
     * Grows the snake by adding a new segment at the tail.
     * The new segment is added in the direction of the tail.
     */
    public void grow() {
        // Get the position of the last body segment
        Position tail = body.get(body.size() - 1);
        
        // Add new segment at the tail position
        body.add(new Position(tail.x, tail.y));
    }
    
    /**
     * Resets the snake to its initial state.
     * Sets the position back to the starting position and resets the direction.
     */
    public void reset() {
        // Reset head position
        headPosition = new Position(10, 10);
        
        // Clear existing body segments
        body.clear();
        
        // Re-initialize body segments
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body.add(new Position(10 - i, 10));
        }
        
        // Reset direction
        direction = Direction.RIGHT;
    }
    
    /**
     * Gets the current head position of the snake.
     *
     * @return The head position of the snake
     */
    public Position getHeadPosition() {
        return headPosition;
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (e.g., from right to left).
     *
     * @param direction The new direction for the snake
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
     * Inner class representing a position in the game grid.
     */
    public static class Position {
        /** X coordinate */
        public int x;
        
        /** Y coordinate */
        public int y;
        
        /**
         * Constructor for Position.
         *
         * @param x X coordinate
         * @param y Y coordinate
         */
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        /**
         * Checks if this position equals another position.
         *
         * @param obj The object to compare with
         * @return True if positions are equal, false otherwise
         */
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Position position = (Position) obj;
            return x == position.x && y == position.y;
        }
        
        /**
         * Returns a hash code value for the position.
         *
         * @return Hash code value
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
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