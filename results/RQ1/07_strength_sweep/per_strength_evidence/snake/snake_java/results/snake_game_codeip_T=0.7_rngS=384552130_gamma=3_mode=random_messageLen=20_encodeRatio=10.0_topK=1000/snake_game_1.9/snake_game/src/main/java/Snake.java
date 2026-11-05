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
    
    // List of positions representing the snake body
    private java.util.List<Position> bodyPositions;
    
    // Direction of snake movement
    private Direction direction;
    
    /**
     * Constructor for Snake class.
     * Initializes the snake with default values.
     */
    public Snake() {
        this.headPosition = new Position(INITIAL_X, INITIAL_Y);
        this.bodyPositions = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        
        // Initialize the snake body with the head position
        bodyPositions.add(new Position(INITIAL_X, INITIAL_Y));
    }
    
    /**
     * Moves the snake in its current direction.
     * Updates the head position and shifts the body positions accordingly.
     */
    public void move() {
        // Save the current head position for body movement
        Position oldHeadPosition = new Position(headPosition.x, headPosition.y);
        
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
        
        // Shift body positions
        for (int i = bodyPositions.size() - 1; i > 0; i--) {
            bodyPositions.set(i, new Position(bodyPositions.get(i - 1).x, bodyPositions.get(i - 1).y));
        }
        
        // Update first body segment to old head position
        if (!bodyPositions.isEmpty()) {
            bodyPositions.set(0, oldHeadPosition);
        }
    }
    
    /**
     * Increases the size of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Add new segment at the end of the body
        Position tailPosition = bodyPositions.get(bodyPositions.size() - 1);
        bodyPositions.add(new Position(tailPosition.x, tailPosition.y));
    }
    
    /**
     * Sets the direction of the snake movement.
     * Prevents 180-degree turns (e.g., from right to left).
     *
     * @param direction the new direction for the snake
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
     * @return the head position of the snake
     */
    public Position getHeadPosition() {
        return headPosition;
    }
    
    /**
     * Gets the list of body positions.
     *
     * @return the list of body positions
     */
    public java.util.List<Position> getBodyPositions() {
        return bodyPositions;
    }
    
    /**
     * Gets the current direction of the snake.
     *
     * @return the direction of the snake
     */
    public Direction getDirection() {
        return direction;
    }
    
    /**
     * Represents the position of an object in the game grid.
     */
    public static class Position {
        public final int x;
        public final int y;
        
        /**
         * Constructor for Position class.
         *
         * @param x the x-coordinate
         * @param y the y-coordinate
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
    
    /**
     * Enum representing possible directions of movement.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}