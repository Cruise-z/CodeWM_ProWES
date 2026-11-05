/**
 * Snake represents the player's snake in the game.
 * It handles movement, growth, and provides access to the snake's head position.
 */
public class Snake {
    private Position head;
    private java.util.List<Position> body;
    
    /**
     * Constructs a new Snake with an initial position.
     */
    public Snake() {
        // Initialize snake with a starting position
        this.head = new Position(10, 10);
        this.body = new java.util.ArrayList<>();
        this.body.add(new Position(10, 10));
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // For simplicity, we'll assume the snake always moves right
        // In a full implementation, this would consider direction input
        Position newHead = new Position(head.x + 1, head.y);
        body.add(0, newHead);  // Add new head at beginning
        head = newHead;
        body.remove(body.size() - 1);  // Remove tail
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Add a new segment at the tail position
        Position tail = body.get(body.size() - 1);
        body.add(new Position(tail.x, tail.y));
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
     * Gets the entire body of the snake.
     *
     * @return the list of positions representing the snake's body
     */
    public java.util.List<Position> getBody() {
        return body;
    }
    
    /**
     * Represents a coordinate position in the game grid.
     */
    public static class Position {
        public final int x;
        public final int y;
        
        /**
         * Constructs a new Position with specified coordinates.
         *
         * @param x the x-coordinate
         * @param y the y-coordinate
         */
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        /**
         * Checks if this position equals another object.
         *
         * @param obj the object to compare with
         * @return true if the objects are equal, false otherwise
         */
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Position position = (Position) obj;
            return x == position.x && y == position.y;
        }
        
        /**
         * Returns a hash code value for the position.
         *
         * @return a hash code value for this position
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}