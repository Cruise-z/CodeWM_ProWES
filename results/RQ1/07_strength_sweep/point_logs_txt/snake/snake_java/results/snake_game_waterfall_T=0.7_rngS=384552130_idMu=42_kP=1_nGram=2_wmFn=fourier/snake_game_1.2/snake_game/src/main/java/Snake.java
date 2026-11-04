/**
 * Snake class represents the snake entity in the game.
 * It handles the snake's movement, growth, and position tracking.
 */
public class Snake {
    /** The head of the snake */
    private Position head;
    
    /** The body segments of the snake */
    private java.util.List<Position> body;
    
    /** The direction the snake is currently moving */
    private Direction direction;

    /**
     * Constructor for the Snake class.
     * Initializes the snake with a starting position and direction.
     */
    public Snake() {
        this.head = new Position(0, 0);
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
    }

    /**
     * Moves the snake in its current direction.
     * The head moves one step in the current direction,
     * and the body follows the head's path.
     */
    public void move() {
        // Save the current head position for body movement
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
        
        // Move body segments
        if (!body.isEmpty()) {
            // Move each body segment to the position of the previous segment
            for (int i = body.size() - 1; i > 0; i--) {
                body.set(i, new Position(body.get(i - 1).getX(), body.get(i - 1).getY()));
            }
            // Move the first body segment to where the old head was
            body.set(0, oldHead);
        }
    }

    /**
     * Grows the snake by adding a new segment at the tail.
     * The new segment is added at the position where the tail was before growth.
     */
    public void grow() {
        // If snake has no body, add segment at head position
        if (body.isEmpty()) {
            body.add(new Position(head.getX(), head.getY()));
        } else {
            // Add new segment at the last position of the body
            Position tail = body.get(body.size() - 1);
            body.add(new Position(tail.getX(), tail.getY()));
        }
    }

    /**
     * Sets the direction of the snake.
     * Prevents 180-degree turns (can't go directly opposite to current direction).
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
     * @return the head position
     */
    public Position getHead() {
        return head;
    }

    /**
     * Sets the position of the snake's head.
     *
     * @param x the x coordinate
     * @param y the y coordinate
     */
    public void setPosition(int x, int y) {
        this.head = new Position(x, y);
        this.body.clear();
    }

    /**
     * Enum representing the possible directions the snake can move.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    /**
     * Class representing a position on the game map.
     */
    public static class Position {
        private int x;
        private int y;

        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Position position = (Position) obj;
            return x == position.x && y == position.y;
        }

        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}