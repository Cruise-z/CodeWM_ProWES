/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and head position tracking.
 */
public class Snake {
    /** The current direction of the snake's movement */
    private Direction direction;
    
    /** The list of body segments representing the snake */
    private java.util.List<Position> body;
    
    /** The initial length of the snake */
    private static final int INITIAL_LENGTH = 3;
    
    /** The initial position of the snake's head */
    private static final Position INITIAL_HEAD_POSITION = new Position(10, 10);

    /**
     * Constructor initializes the snake with default values.
     */
    public Snake() {
        this.direction = Direction.RIGHT;
        this.body = new java.util.ArrayList<>();
        
        // Initialize the snake body with default positions
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body.add(new Position(INITIAL_HEAD_POSITION.x - i, INITIAL_HEAD_POSITION.y));
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * Updates the body positions accordingly.
     */
    public void move() {
        // Calculate new head position based on current direction
        Position newHead = calculateNewHeadPosition();
        
        // Add new head position to the beginning of the body list
        body.add(0, newHead);
        
        // Remove the tail segment (last element) to simulate movement
        body.remove(body.size() - 1);
    }
    
    /**
     * Calculates the new head position based on the current direction.
     *
     * @return the new head position
     */
    private Position calculateNewHeadPosition() {
        Position currentHead = getHead();
        switch (direction) {
            case UP:
                return new Position(currentHead.x, currentHead.y - 1);
            case DOWN:
                return new Position(currentHead.x, currentHead.y + 1);
            case LEFT:
                return new Position(currentHead.x - 1, currentHead.y);
            case RIGHT:
                return new Position(currentHead.x + 1, currentHead.y);
            default:
                throw new IllegalStateException("Unexpected direction: " + direction);
        }
    }
    
    /**
     * Makes the snake grow by adding a new segment at the tail.
     */
    public void grow() {
        // Get the last segment (tail) of the snake
        Position tail = body.get(body.size() - 1);
        
        // Add a new segment at the tail position
        body.add(tail);
    }
    
    /**
     * Gets the current head position of the snake.
     *
     * @return the head position
     */
    public Position getHead() {
        return body.get(0);
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (e.g., from UP to DOWN).
     *
     * @param direction the new direction to set
     * @throws IllegalArgumentException if attempting to turn 180 degrees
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
     * @return the current direction
     */
    public Direction getDirection() {
        return direction;
    }
    
    /**
     * Gets the body segments of the snake.
     *
     * @return the list of body positions
     */
    public java.util.List<Position> getBody() {
        return new java.util.ArrayList<>(body);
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
    
    /**
     * Class representing a position on the game map.
     */
    public static class Position {
        /** X coordinate of the position */
        public final int x;
        
        /** Y coordinate of the position */
        public final int y;
        
        /**
         * Constructor for Position.
         *
         * @param x the x coordinate
         * @param y the y coordinate
         */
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
}