/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and collision detection.
 */
public class Snake {
    /** The current position of the snake's head */
    private Position headPosition;
    
    /** The body segments of the snake */
    private java.util.List<Position> body;
    
    /** The direction the snake is currently moving */
    private Direction direction;
    
    /** Default snake length */
    private static final int DEFAULT_LENGTH = 3;
    
    /** Default starting position */
    private static final Position DEFAULT_START_POSITION = new Position(10, 10);
    
    /** Default starting direction */
    private static final Direction DEFAULT_DIRECTION = Direction.RIGHT;
    
    /**
     * Constructor for the Snake class.
     * Initializes the snake with default values.
     */
    public Snake() {
        this.headPosition = DEFAULT_START_POSITION;
        this.direction = DEFAULT_DIRECTION;
        this.body = new java.util.ArrayList<>();
        
        // Initialize the snake body with default length
        for (int i = 0; i < DEFAULT_LENGTH; i++) {
            body.add(new Position(headPosition.getX() - i, headPosition.getY()));
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // Save the current head position to become the new body segment
        Position newHead = new Position(headPosition.getX(), headPosition.getY());
        
        // Move the head according to the current direction
        switch (direction) {
            case UP:
                newHead.setY(newHead.getY() - 1);
                break;
            case DOWN:
                newHead.setY(newHead.getY() + 1);
                break;
            case LEFT:
                newHead.setX(newHead.getX() - 1);
                break;
            case RIGHT:
                newHead.setX(newHead.getX() + 1);
                break;
        }
        
        // Add the new head position to the front of the body
        body.add(0, newHead);
        
        // Remove the last segment (tail) to maintain snake length
        body.remove(body.size() - 1);
        
        // Update the head position
        headPosition = newHead;
    }
    
    /**
     * Grows the snake by adding a new segment at the tail.
     * The snake grows when it eats food.
     */
    public void grow() {
        // Get the position of the tail
        Position tail = body.get(body.size() - 1);
        
        // Add a new segment at the tail position
        body.add(tail);
    }
    
    /**
     * Resets the snake to its initial state.
     * This includes resetting position, direction, and body.
     */
    public void reset() {
        this.headPosition = DEFAULT_START_POSITION;
        this.direction = DEFAULT_DIRECTION;
        this.body.clear();
        
        // Reinitialize the snake body with default length
        for (int i = 0; i < DEFAULT_LENGTH; i++) {
            body.add(new Position(headPosition.getX() - i, headPosition.getY()));
        }
    }
    
    /**
     * Checks if the snake has collided with itself.
     * 
     * @return true if the snake has collided with itself, false otherwise
     */
    public boolean checkSelfCollision() {
        // Check if the head position intersects with any body segment
        for (int i = 1; i < body.size(); i++) { // Start from 1 to skip head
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
     * Sets the direction of the snake movement.
     * 
     * @param direction the new direction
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
     * @return list of body positions
     */
    public java.util.List<Position> getBody() {
        return new java.util.ArrayList<>(body);
    }
}