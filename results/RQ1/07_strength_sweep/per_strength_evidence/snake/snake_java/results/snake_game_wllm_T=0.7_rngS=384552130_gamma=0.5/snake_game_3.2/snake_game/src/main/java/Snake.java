/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and position tracking.
 */
public class Snake {
    /** The current position of the snake's head */
    private Position headPosition;
    
    /** The body segments of the snake */
    private java.util.List<Position> body;
    
    /** The direction in which the snake is moving */
    private Direction direction;

    /**
     * Default constructor for the Snake class.
     * Initializes the snake with default position, body, and direction.
     */
    public Snake() {
        this.headPosition = new Position(0, 0);
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
    }

    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // Save current head position as the new tail
        body.add(new Position(headPosition.getX(), headPosition.getY()));
        
        // Calculate new head position based on direction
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
    }

    /**
     * Grows the snake by adding a new segment at the tail.
     * This is called when the snake eats food.
     */
    public void grow() {
        // Add a new segment at the tail position
        if (!body.isEmpty()) {
            Position tail = body.get(body.size() - 1);
            body.add(new Position(tail.getX(), tail.getY()));
        }
    }

    /**
     * Sets the direction of the snake movement.
     * 
     * @param direction The new direction to set
     */
    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    /**
     * Gets the current head position of the snake.
     * 
     * @return The head position
     */
    public Position getHeadPosition() {
        return headPosition;
    }

    /**
     * Sets the position of the snake's head.
     * 
     * @param position The new head position
     */
    public void setPosition(Position position) {
        this.headPosition = position;
    }

    /**
     * Gets the current body segments of the snake.
     * 
     * @return The body segments
     */
    public java.util.List<Position> getBody() {
        return body;
    }

    /**
     * Gets the current direction of the snake.
     * 
     * @return The direction
     */
    public Direction getDirection() {
        return direction;
    }

    /**
     * Enum representing the possible directions the snake can move.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    /**
     * Class representing a position in the game grid.
     */
    public static class Position {
        private int x;
        private int y;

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
         * Gets the x coordinate.
         * 
         * @return The x coordinate
         */
        public int getX() {
            return x;
        }

        /**
         * Gets the y coordinate.
         * 
         * @return The y coordinate
         */
        public int getY() {
            return y;
        }

        /**
         * Checks if this position equals another position.
         * 
         * @param obj The other position to compare with
         * @return True if positions are equal, false otherwise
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
         * @return The hash code
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}