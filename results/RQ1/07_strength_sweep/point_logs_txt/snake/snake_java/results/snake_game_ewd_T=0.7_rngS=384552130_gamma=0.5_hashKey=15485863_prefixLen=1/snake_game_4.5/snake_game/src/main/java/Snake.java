/**
 * Snake class represents the snake entity in the game.
 * It handles the snake's movement, growth, and position tracking.
 */
public class Snake {
    // Default snake starting position
    private static final int DEFAULT_START_X = 10;
    private static final int DEFAULT_START_Y = 10;
    
    // Current position of the snake's head
    private Position head;
    
    // List of positions representing the snake body
    private java.util.List<Position> body;
    
    // Direction the snake is currently moving
    private Direction direction;

    /**
     * Constructor initializes the snake with a default starting position and direction.
     */
    public Snake() {
        this.head = new Position(DEFAULT_START_X, DEFAULT_START_Y);
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
    }

    /**
     * Moves the snake one step in its current direction.
     * The head moves, and the body follows.
     */
    public void move() {
        // Store the current head position for body movement
        Position oldHead = new Position(head.getX(), head.getY());
        
        // Move head according to direction
        switch (direction) {
            case UP:
                head = new Position(head.getX(), head.getY() - 1);
                break;
            case DOWN:
                head = new Position(head.getX(), head.getY() + 1);
                break;
            case LEFT:
                head = new Position(head.getX() - 1, head.getY());
                break;
            case RIGHT:
                head = new Position(head.getX() + 1, head.getY());
                break;
        }
        
        // Update body positions
        if (!body.isEmpty()) {
            // Move each body segment to the previous position
            for (int i = body.size() - 1; i > 0; i--) {
                body.set(i, body.get(i - 1));
            }
            // Move the first body segment to where the old head was
            body.set(0, oldHead);
        }
    }

    /**
     * Grows the snake by adding a new segment at the tail.
     * The new segment is added at the last position of the body,
     * or at the head position if body is empty.
     */
    public void grow() {
        if (body.isEmpty()) {
            // If no body segments, add one at the head position
            body.add(new Position(head.getX(), head.getY()));
        } else {
            // Add new segment at the end of the body
            Position tail = body.get(body.size() - 1);
            body.add(new Position(tail.getX(), tail.getY()));
        }
    }

    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (e.g., from right to left).
     * 
     * @param direction the new direction to set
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
     * Gets the current head position of the snake.
     * 
     * @return the head position
     */
    public Position getHead() {
        return head;
    }

    /**
     * Gets the list of body positions.
     * 
     * @return the list of body positions
     */
    public java.util.List<Position> getBody() {
        return body;
    }

    /**
     * Checks if the snake collides with itself.
     * 
     * @return true if collision detected, false otherwise
     */
    public boolean collidesWithSelf() {
        // Check if head collides with any body segment
        for (Position segment : body) {
            if (head.equals(segment)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Enumeration representing possible directions for snake movement.
     */
    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }

    /**
     * Inner class to represent a position on the game map.
     */
    public static class Position {
        private final int x;
        private final int y;

        /**
         * Constructs a new Position object.
         * 
         * @param x the x-coordinate
         * @param y the y-coordinate
         */
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }

        /**
         * Gets the x-coordinate.
         * 
         * @return the x-coordinate
         */
        public int getX() {
            return x;
        }

        /**
         * Gets the y-coordinate.
         * 
         * @return the y-coordinate
         */
        public int getY() {
            return y;
        }

        /**
         * Compares this Position with another object for equality.
         * 
         * @param obj the object to compare with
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
         * Generates a hash code for this Position.
         * 
         * @return the hash code
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}