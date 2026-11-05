/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and position tracking.
 */
public class Snake {
    /** The head of the snake */
    private Position head;
    
    /** The body segments of the snake */
    private java.util.List<Position> body;
    
    /** The direction the snake is currently moving */
    private Direction direction;
    
    /** Default constructor for Snake class */
    public Snake() {
        this.head = new Position(0, 0);
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves, and the body follows the head's path.
     */
    public void move() {
        // Save current head position
        Position oldHead = new Position(head.x, head.y);
        
        // Move head based on direction
        switch (direction) {
            case UP:
                head.y -= 1;
                break;
            case DOWN:
                head.y += 1;
                break;
            case LEFT:
                head.x -= 1;
                break;
            case RIGHT:
                head.x += 1;
                break;
        }
        
        // Update body: shift all positions forward
        if (!body.isEmpty()) {
            // Move the last body segment to the previous head position
            body.add(0, oldHead);
            // Remove the last segment to maintain length
            body.remove(body.size() - 1);
        }
    }
    
    /**
     * Increases the snake's length by adding a new segment at the tail.
     */
    public void grow() {
        // If body is empty, add a segment at the head's previous position
        if (body.isEmpty()) {
            body.add(new Position(head.x, head.y));
        } else {
            // Add a segment at the tail position
            Position tail = body.get(body.size() - 1);
            body.add(new Position(tail.x, tail.y));
        }
    }
    
    /**
     * Gets the current head position of the snake.
     *
     * @return The head position of the snake
     */
    public Position getHead() {
        return head;
    }
    
    /**
     * Sets the position of the snake's head.
     *
     * @param x The x coordinate of the head
     * @param y The y coordinate of the head
     */
    public void setPosition(int x, int y) {
        head.x = x;
        head.y = y;
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (can't go directly opposite).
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
        for (Position segment : body) {
            if (head.equals(segment)) {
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
         * @param x The x coordinate
         * @param y The y coordinate
         */
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        /**
         * Compares two positions for equality.
         *
         * @param obj The object to compare with
         * @return true if positions are equal, false otherwise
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
         * Generates hash code for the position.
         *
         * @return Hash code value
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
    
    /**
     * Enum representing possible directions for the snake.
     */
    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}