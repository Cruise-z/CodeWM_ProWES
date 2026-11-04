/**
 * Snake represents the player-controlled entity in the game.
 * It handles movement, growth, and provides information about its position.
 */
public class Snake {
    // Default initial position of the snake (x, y)
    private static final int INITIAL_X = 10;
    private static final int INITIAL_Y = 10;
    
    // Current position of the snake's head
    private Position headPosition;
    
    // Direction the snake is currently moving
    private Direction direction;
    
    // Constructor initializes the snake at the default position
    public Snake() {
        this.headPosition = new Position(INITIAL_X, INITIAL_Y);
        this.direction = Direction.RIGHT;
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The snake's head moves, and the body follows.
     */
    public void move() {
        switch (direction) {
            case UP:
                headPosition.setY(headPosition.getY() - 1);
                break;
            case DOWN:
                headPosition.setY(headPosition.getY() + 1);
                break;
            case LEFT:
                headPosition.setX(headPosition.getX() - 1);
                break;
            case RIGHT:
                headPosition.setX(headPosition.getX() + 1);
                break;
        }
    }
    
    /**
     * Increases the length of the snake by one segment.
     * In a real implementation, this would involve adding a new segment to the body.
     */
    public void grow() {
        // In a more complex implementation, this would add a new segment
        // For now, we just indicate that the snake has grown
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
     * Sets the direction the snake should move next.
     *
     * @param direction New direction for the snake
     */
    public void setDirection(Direction direction) {
        this.direction = direction;
    }
    
    /**
     * Gets the current direction of the snake.
     *
     * @return Current direction of the snake
     */
    public Direction getDirection() {
        return direction;
    }
}