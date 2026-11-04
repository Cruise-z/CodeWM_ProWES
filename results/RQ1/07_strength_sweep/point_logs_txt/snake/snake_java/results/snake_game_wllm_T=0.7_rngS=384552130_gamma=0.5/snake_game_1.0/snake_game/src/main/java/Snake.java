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
    
    /** The initial position of the snake */
    private Position initialPosition;
    
    /**
     * Default constructor for Snake class.
     * Initializes the snake with default values.
     */
    public Snake() {
        this.head = new Position(0, 0);
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        this.initialPosition = new Position(0, 0);
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the body follows.
     */
    public void move() {
        // Save current head position for body movement
        Position oldHead = new Position(head.getX(), head.getY());
        
        // Move head based on direction
        switch (direction) {
            case UP:
                head.setY(head.getY() - 1);
                break;
            case DOWN:
                head.setY(head.getY() + 1);
                break;
            case LEFT:
                head.setX(head.getX() - 1);
                break;
            case RIGHT:
                head.setX(head.getX() + 1);
                break;
        }
        
        // Update body segments
        if (!body.isEmpty()) {
            // Move each body segment to the previous position
            for (int i = body.size() - 1; i > 0; i--) {
                body.set(i, new Position(body.get(i - 1).getX(), body.get(i - 1).getY()));
            }
            // Move the first body segment to the old head position
            body.set(0, oldHead);
        }
    }
    
    /**
     * Grows the snake by adding a new segment at the tail.
     * This is called when the snake eats food.
     */
    public void grow() {
        // If body is empty, add segment at initial position
        if (body.isEmpty()) {
            body.add(new Position(initialPosition.getX(), initialPosition.getY()));
        } else {
            // Add new segment at the end of the body
            Position tail = body.get(body.size() - 1);
            body.add(new Position(tail.getX(), tail.getY()));
        }
    }
    
    /**
     * Sets the initial position of the snake.
     * 
     * @param x The x-coordinate of the initial position
     * @param y The y-coordinate of the initial position
     */
    public void setInitialPosition(int x, int y) {
        this.initialPosition.setX(x);
        this.initialPosition.setY(y);
        this.head.setX(x);
        this.head.setY(y);
        this.body.clear();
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
     * Gets the current body segments of the snake.
     * 
     * @return The list of body segments
     */
    public java.util.List<Position> getBody() {
        return body;
    }
    
    /**
     * Changes the direction of the snake.
     * 
     * @param direction The new direction for the snake
     */
    public void setDirection(Direction direction) {
        this.direction = direction;
    }
    
    /**
     * Gets the current direction of the snake.
     * 
     * @return The current direction of the snake
     */
    public Direction getDirection() {
        return direction;
    }
}