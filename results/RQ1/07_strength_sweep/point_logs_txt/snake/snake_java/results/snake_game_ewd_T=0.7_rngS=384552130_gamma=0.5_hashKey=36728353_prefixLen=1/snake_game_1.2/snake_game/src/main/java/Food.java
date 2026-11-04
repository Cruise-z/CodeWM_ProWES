/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption logic.
 */
public class Food {
    /** The current position of the food */
    private Position position;
    
    /** The default food position */
    private static final Position DEFAULT_POSITION = new Position(5, 5);
    
    /**
     * Default constructor for the Food class.
     * Initializes the food with default values.
     */
    public Food() {
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Generates new food at a random position on the game map.
     * In a real implementation, this would place food at a random location
     * that doesn't collide with the snake.
     */
    public void generate() {
        // For simplicity, we'll just place food at a fixed position
        // In a full implementation, this would use a random generator
        // and avoid placing food on snake segments
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Checks if the snake has consumed the food.
     * This is determined by checking if the snake's head position matches
     * the food position.
     *
     * @param snake The snake entity to check against
     * @return true if food is consumed, false otherwise
     */
    public boolean isConsumed(Snake snake) {
        return snake.getHead().equals(this.position);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The food position
     */
    public Position getPosition() {
        return position;
    }
    
    /**
     * Inner class representing a position on the game grid.
     */
    public static class Position {
        /** X coordinate of the position */
        public int x;
        
        /** Y coordinate of the position */
        public int y;
        
        /**
         * Constructor for Position.
         *
         * @param x X coordinate
         * @param y Y coordinate
         */
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        /**
         * Checks equality with another Position object.
         *
         * @param obj The object to compare with
         * @return true if equal, false otherwise
         */
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Position position = (Position) obj;
            return x == position.x && y == position.y;
        }
        
        /**
         * Generates hash code for the Position.
         *
         * @return Hash code value
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}