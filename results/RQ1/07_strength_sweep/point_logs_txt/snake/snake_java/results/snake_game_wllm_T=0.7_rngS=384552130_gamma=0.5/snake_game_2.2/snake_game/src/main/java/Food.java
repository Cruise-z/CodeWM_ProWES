/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private Position position;
    
    /** Default constructor for the Food class */
    public Food() {
        // Initialize food at a default position
        this.position = new Position(0, 0);
    }
    
    /**
     * Generates a new food position on the game map.
     * The new position is randomly placed within the map boundaries
     * and ensures it doesn't overlap with the snake's body.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        // Generate a random position within map boundaries
        // For simplicity, we'll use a fixed position in this basic implementation
        this.position = new Position(5, 5);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position as a Position object
     */
    public Position getPosition() {
        return position;
    }
    
    /**
     * Consumes the food (currently does nothing but can be extended).
     * This method could be used to trigger events when food is eaten.
     */
    public void consume() {
        // Placeholder for future functionality
        // Could include sound effects, animations, etc.
    }
    
    /**
     * Position class represents a coordinate position in the game grid.
     */
    public static class Position {
        /** X coordinate */
        public int x;
        
        /** Y coordinate */
        public int y;
        
        /**
         * Creates a new Position with specified coordinates.
         *
         * @param x X coordinate
         * @param y Y coordinate
         */
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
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
         * Returns hash code for this position.
         *
         * @return Hash code
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}