/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and collision detection.
 */
public class Snake {
    /** The current position of the snake's head */
    private Position headPosition;
    
    /** The list of positions representing the snake's body */
    private java.util.List<Position> body;
    
    /** The direction the snake is moving */
    private Direction direction;
    
    /** The initial length of the snake */
    private static final int INITIAL_LENGTH = 3;
    
    /**
     * Default constructor initializes the snake with a default position and direction.
     */
    public Snake() {
        // Initialize snake at the center of the map
        this.headPosition = new Position(10, 10);
        this.direction = Direction.RIGHT;
        this.body = new java.util.ArrayList<>();
        
        // Initialize body segments
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body.add(new Position(headPosition.getX() - i, headPosition.getY()));
        }
    }
    
    /**
     * Moves the snake in its current direction.
     * Updates the head position and shifts the body segments.
     */
    public void move() {
        // Save current head position
        Position oldHead = new Position(headPosition.getX(), headPosition.getY());
        
        // Move head based on direction
        switch (direction) {
            case UP:
                headPosition = new Position(headPosition.getX(), headPosition.getY() - 1);
                break;
            case DOWN:
                headPosition = new Position(headPosition.getX(), headPosition.getY() + 1);
                break;
            case LEFT:
                headPosition = new Position(headPosition.getX() - 1, headPosition.getY());
                break;
            case RIGHT:
                headPosition = new Position(headPosition.getX() + 1, headPosition.getY());
                break;
        }
        
        // Shift body segments
        for (int i = body.size() - 1; i > 0; i--) {
            body.set(i, new Position(body.get(i - 1).getX(), body.get(i - 1).getY()));
        }
        
        // Update first body segment to old head position
        if (!body.isEmpty()) {
            body.set(0, oldHead);
        }
    }
    
    /**
     * Grows the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Add new segment at the tail position
        if (!body.isEmpty()) {
            Position tail = body.get(body.size() - 1);
            body.add(new Position(tail.getX(), tail.getY()));
        }
    }
    
    /**
     * Checks if the snake collides with itself.
     *
     * @return true if the snake collides with itself, false otherwise
     */
    public boolean checkSelfCollision() {
        // Check if head collides with any body segment
        for (int i = 0; i < body.size(); i++) {
            if (headPosition.equals(body.get(i))) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Gets the current head position of the snake.
     *
     * @return the head position
     */
    public Position getHeadPosition() {
        return headPosition;
    }
    
    /**
     * Sets the direction of the snake.
     *
     * @param direction the new direction
     */
    public void setDirection(Direction direction) {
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
}