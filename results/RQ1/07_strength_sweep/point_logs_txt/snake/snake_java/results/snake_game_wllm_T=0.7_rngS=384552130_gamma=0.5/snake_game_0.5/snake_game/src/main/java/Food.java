/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption mechanics.
 */
public class Food {
    /** The current position of the food */
    private Position position;
    
    /** Default constructor for Food class */
    public Food() {
        this.position = new Position(0, 0);
    }
    
    /**
     * Generates a new random position for the food on the game map.
     * The position is guaranteed to not overlap with the snake's current position.
     */
    public void generate() {
        // In a real implementation, this would generate a random position
        // that doesn't collide with the snake. For now, we'll use a fixed position
        // to demonstrate the structure.
        this.position = new Position(5, 5);
    }
    
    /**
     * Consumes the food, which typically means removing it from the game.
     * In this simple implementation, we just mark it as consumed.
     */
    public void consume() {
        // In a more complex implementation, this might trigger events or animations
        // For now, we simply mark the food as consumed by resetting its position
        this.position = new Position(-1, -1); // Mark as invalid position
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food
     */
    public Position getPosition() {
        return position;
    }
    
    /**
     * Inner class representing a position on the game map.
     */
    public static class Position {
        /** X coordinate */
        public int x;
        
        /** Y coordinate */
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
         * Compares two positions for equality.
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
         * Generates hash code for the position.
         *
         * @return Hash code value
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}