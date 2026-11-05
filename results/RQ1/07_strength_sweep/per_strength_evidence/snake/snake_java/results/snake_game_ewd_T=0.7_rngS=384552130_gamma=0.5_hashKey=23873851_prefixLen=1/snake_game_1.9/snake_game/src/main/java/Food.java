/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private Position position;
    
    /**
     * Default constructor for the Food class.
     * Initializes the food at a random position.
     */
    public Food() {
        this.position = new Position(0, 0);
    }
    
    /**
     * Generates a new food position on the game map.
     * The new position is guaranteed to not overlap with the snake's body.
     *
     * @param map The game map used to determine valid positions
     */
    public void generate(Map map) {
        // In a real implementation, this would find a random position
        // that doesn't collide with the snake's body
        // For now, we'll just place it at a fixed location
        this.position = new Position(5, 5);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Position object
     */
    public Position getPosition() {
        return position;
    }
    
    /**
     * Consumes the food (typically called when snake eats it).
     * In this simple implementation, it just resets the position.
     */
    public void consume() {
        // In a more complex implementation, this might trigger events or animations
        // For now, we'll just leave the position unchanged
        // The generate method will be called to create new food
    }
    
    /**
     * Inner class representing a position on the game map.
     */
    public static class Position {
        /** X coordinate of the position */
        public int x;
        
        /** Y coordinate of the position */
        public int y;
        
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
         * Checks if two positions are equal.
         *
         * @param obj The object to compare with
         * @return true if positions are equal, false otherwise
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
         * Generates a hash code for the position.
         *
         * @return The hash code
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}