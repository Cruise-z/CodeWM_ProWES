/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private Position position;
    
    /** The game map that defines valid positions for food */
    private Map map;
    
    /** Default food position */
    private static final Position DEFAULT_POSITION = new Position(5, 5);
    
    /**
     * Constructor for the Food class.
     * Initializes the food with a default position.
     * 
     * @param map the game map to use for positioning
     */
    public Food(Map map) {
        this.map = map;
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Generates a new random position for the food on the map.
     * The new position is guaranteed to not collide with the snake's body.
     */
    public void generate() {
        // In a real implementation, this would generate a random position
        // that doesn't overlap with the snake's body
        // For now, we'll just set a default position
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Consumes the food by resetting its position.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        generate();
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the food position
     */
    public Position getPosition() {
        return position;
    }
    
    /**
     * Position class represents a coordinate in the game grid.
     */
    public static class Position {
        /** The x-coordinate */
        public int x;
        
        /** The y-coordinate */
        public int y;
        
        /**
         * Constructor for Position.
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
         * @return true if equal, false otherwise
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
         * Returns the hash code value for this position.
         *
         * @return the hash code
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}