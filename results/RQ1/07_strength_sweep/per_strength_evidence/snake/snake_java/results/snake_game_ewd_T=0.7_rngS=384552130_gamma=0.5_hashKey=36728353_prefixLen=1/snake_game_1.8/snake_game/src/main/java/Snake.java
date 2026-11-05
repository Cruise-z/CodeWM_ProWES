/**
 * Snake class represents the snake entity in the game.
 * It handles the snake's movement, growth, and position tracking.
 */
public class Snake {
    /** The head of the snake */
    private Position head;
    
    /** The body segments of the snake */
    private java.util.List<Position> body;
    
    /** The direction the snake is currently moving */
    private Direction direction;
    
    /** The default size of the snake */
    private static final int DEFAULT_SIZE = 3;
    
    /**
     * Default constructor for the Snake class.
     * Initializes the snake with a default size and position.
     */
    public Snake() {
        this.head = new Position(10, 10);
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        
        // Initialize the body segments
        for (int i = 0; i < DEFAULT_SIZE; i++) {
            body.add(new Position(10 - i, 10));
        }
    }
    
    /**
     * Moves the snake in its current direction.
     * Updates the head position and shifts the body segments.
     */
    public void move() {
        // Save the current head position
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
        
        // Shift body segments
        for (int i = body.size() - 1; i > 0; i--) {
            body.set(i, new Position(body.get(i - 1).x, body.get(i - 1).y));
        }
        
        // Update the first body segment to the previous head position
        if (!body.isEmpty()) {
            body.set(0, oldHead);
        }
    }
    
    /**
     * Grows the snake by adding a new segment at the tail.
     * The new segment is added in the direction of the last body segment.
     */
    public void grow() {
        // Get the last body segment
        Position tail = body.get(body.size() - 1);
        
        // Add a new segment at the tail position
        body.add(new Position(tail.x, tail.y));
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
     * Sets the direction of the snake.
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
     * Checks if the snake has collided with itself.
     *
     * @return true if the snake has collided with itself, false otherwise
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
    
    /**
     * Inner class representing a position on the game map.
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
         * Compares this position with another object for equality.
         *
         * @param obj The object to compare with
         * @return true if the objects are equal, false otherwise
         */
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
        
        /**
         * Returns the hash code for this position.
         *
         * @return The hash code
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
        UP, DOWN, LEFT, RIGHT
    }
}