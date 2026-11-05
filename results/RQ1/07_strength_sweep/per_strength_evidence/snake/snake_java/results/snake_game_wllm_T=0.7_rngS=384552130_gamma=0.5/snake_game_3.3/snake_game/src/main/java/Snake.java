/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and collision detection.
 */
public class Snake {
    /** The body parts of the snake represented as a list of positions */
    private java.util.List<Position> body;
    
    /** The current direction of the snake's movement */
    private Direction direction;
    
    /** The default initial length of the snake */
    private static final int INITIAL_LENGTH = 3;
    
    /** The default initial position of the snake's head */
    private static final Position INITIAL_POSITION = new Position(10, 10);
    
    /** The default initial direction of the snake */
    private static final Direction INITIAL_DIRECTION = Direction.RIGHT;

    /**
     * Constructor for the Snake class.
     * Initializes the snake with a default body and direction.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = INITIAL_DIRECTION;
        
        // Initialize the snake body with default length
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body.add(new Position(INITIAL_POSITION.getX() - i, INITIAL_POSITION.getY()));
        }
    }

    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // Get the current head position
        Position head = body.get(0);
        
        // Calculate new head position based on direction
        Position newHead = new Position(head.getX(), head.getY());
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
        
        // Add the new head position to the front
        body.add(0, newHead);
        
        // Remove the tail (last element) to simulate movement
        body.remove(body.size() - 1);
    }

    /**
     * Grows the snake by adding a new segment at the tail.
     * This is called when the snake eats food.
     */
    public void grow() {
        // Get the current tail position
        Position tail = body.get(body.size() - 1);
        
        // Add a new segment at the tail position
        body.add(tail);
    }

    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (e.g., from right to left).
     *
     * @param newDirection The new direction to set
     */
    public void changeDirection(Direction newDirection) {
        // Prevent 180-degree turns
        if ((this.direction == Direction.UP && newDirection != Direction.DOWN) ||
            (this.direction == Direction.DOWN && newDirection != Direction.UP) ||
            (this.direction == Direction.LEFT && newDirection != Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && newDirection != Direction.LEFT)) {
            this.direction = newDirection;
        }
    }

    /**
     * Checks if the snake has collided with itself.
     *
     * @return true if the snake has collided with itself, false otherwise
     */
    public boolean checkSelfCollision() {
        Position head = getHeadPosition();
        // Check if the head position matches any body segment except the head itself
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        return false;
    }

    /**
     * Gets the current head position of the snake.
     *
     * @return The position of the snake's head
     */
    public Position getHeadPosition() {
        return body.get(0);
    }

    /**
     * Gets the current body of the snake.
     *
     * @return The list of positions representing the snake's body
     */
    public java.util.List<Position> getBody() {
        return new java.util.ArrayList<>(body);
    }

    /**
     * Gets the current direction of the snake.
     *
     * @return The direction of the snake
     */
    public Direction getDirection() {
        return direction;
    }
}