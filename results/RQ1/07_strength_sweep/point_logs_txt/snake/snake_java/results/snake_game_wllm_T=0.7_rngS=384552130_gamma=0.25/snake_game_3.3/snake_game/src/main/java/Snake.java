/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and position tracking.
 */
public class Snake {
    /** The current position of the snake's head */
    private Position head;
    
    /** The body segments of the snake */
    private java.util.List<Position> body;
    
    /** The direction the snake is currently moving */
    private Direction direction;
    
    /** The initial length of the snake */
    private static final int INITIAL_LENGTH = 3;
    
    /**
     * Constructor initializes the snake with default position and direction.
     */
    public Snake() {
        this.head = new Position(10, 10);
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        
        // Initialize the body segments
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body.add(new Position(10 - i, 10));
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves, and the tail follows.
     */
    public void move() {
        // Calculate new head position based on direction
        Position newHead = new Position(head.x, head.y);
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
        head = newHead;
        
        // Move body segments
        for (int i = body.size() - 1; i > 0; i--) {
            body.set(i, new Position(body.get(i - 1).x, body.get(i - 1).y));
        }
        
        // Update first body segment to match head position
        if (!body.isEmpty()) {
            body.set(0, new Position(head.x, head.y));
        }
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Add a new segment at the tail position
        Position tail = body.get(body.size() - 1);
        body.add(new Position(tail.x, tail.y));
    }
    
    /**
     * Resets the snake to its initial state.
     */
    public void reset() {
        this.head = new Position(10, 10);
        this.body.clear();
        this.direction = Direction.RIGHT;
        
        // Reinitialize the body segments
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body.add(new Position(10 - i, 10));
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
     * @return The list of body positions
     */
    public java.util.List<Position> getBody() {
        return body;
    }
    
    /**
     * Sets the direction the snake should move next.
     *
     * @param direction The new direction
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
     * @return true if collision occurred, false otherwise
     */
    public boolean checkSelfCollision() {
        // Check if head collides with any body segment
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Enum representing the possible directions the snake can move.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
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
         * Constructs a new position with given coordinates.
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
         * @return true if equal, false otherwise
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
         * Returns a hash code value for the position.
         *
         * @return Hash code value
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}