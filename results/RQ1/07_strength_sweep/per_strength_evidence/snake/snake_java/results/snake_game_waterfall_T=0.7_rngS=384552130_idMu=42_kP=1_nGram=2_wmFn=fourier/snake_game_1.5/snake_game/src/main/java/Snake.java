/**
 * Snake class represents the snake entity in the game.
 * It handles the snake's movement, growth, and collision detection.
 */
public class Snake {
    /** The body segments of the snake */
    private java.util.List<Point> body;
    
    /** The direction in which the snake is moving */
    private Direction direction;
    
    /** The initial length of the snake */
    private static final int INITIAL_LENGTH = 3;
    
    /** The starting position of the snake */
    private static final Point INITIAL_POSITION = new Point(10, 10);

    /**
     * Constructor for the Snake class.
     * Initializes the snake with its initial position and direction.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        reset();
    }

    /**
     * Resets the snake to its initial state.
     * Clears the body and repositions the snake.
     */
    public void reset() {
        body.clear();
        // Initialize snake body with initial position and length
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body.add(new Point(INITIAL_POSITION.x - i, INITIAL_POSITION.y));
        }
    }

    /**
     * Moves the snake in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // Get the current head position
        Point head = body.get(0);
        
        // Calculate new head position based on direction
        Point newHead = new Point(head.x, head.y);
        switch (direction) {
            case UP:
                newHead.y--;
                break;
            case DOWN:
                newHead.y++;
                break;
            case LEFT:
                newHead.x--;
                break;
            case RIGHT:
                newHead.x++;
                break;
        }
        
        // Add new head position
        body.add(0, newHead);
        
        // Remove the tail segment
        body.remove(body.size() - 1);
    }

    /**
     * Grows the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Get the last segment (tail)
        Point tail = body.get(body.size() - 1);
        
        // Add new segment at the tail position
        body.add(new Point(tail.x, tail.y));
    }

    /**
     * Checks if the snake has collided with itself.
     *
     * @return true if the snake has collided with itself, false otherwise
     */
    public boolean hasCollidedWithSelf() {
        Point head = getHead();
        // Check if head collides with any body segment except the head itself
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
     * @return the head position as a Point
     */
    public Point getHead() {
        return body.get(0);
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
     * @return the list of body segments
     */
    public java.util.List<Point> getBody() {
        return new java.util.ArrayList<>(body);
    }
}

/**
 * Enum representing the possible directions the snake can move.
 */
enum Direction {
    UP, DOWN, LEFT, RIGHT
}

/**
 * Point class to represent coordinates in the game grid.
 */
class Point {
    /** X coordinate */
    public final int x;
    
    /** Y coordinate */
    public final int y;

    /**
     * Constructs a Point with specified coordinates.
     *
     * @param x the x coordinate
     * @param y the y coordinate
     */
    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Checks if this Point is equal to another object.
     *
     * @param obj the object to compare with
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
        Point point = (Point) obj;
        return x == point.x && y == point.y;
    }

    /**
     * Returns a hash code value for the Point.
     *
     * @return a hash code value for this Point
     */
    @Override
    public int hashCode() {
        return java.util.Objects.hash(x, y);
    }
}