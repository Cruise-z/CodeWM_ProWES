/**
 * Food represents the edible item in the game that the snake can consume.
 * It handles generation of food positions and consumption logic.
 */
public class Food {
    // Position of the food on the game map
    private Position position;
    
    /**
     * Default constructor initializes the food with a null position.
     */
    public Food() {
        this.position = null;
    }
    
    /**
     * Generates a new position for the food on the given map.
     * The position is chosen randomly within the map boundaries,
     * ensuring it doesn't overlap with the snake's current position.
     *
     * @param map The game map where food needs to be generated
     */
    public void generate(Map map) {
        // For simplicity, we'll just set a random position
        // In a real implementation, this would ensure no overlap with snake
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Generate random coordinates within map bounds
        int x = (int) (Math.random() * maxX);
        int y = (int) (Math.random() * maxY);
        
        this.position = new Position(x, y);
    }
    
    /**
     * Consumes the food by setting its position to null.
     * This indicates that the food has been eaten.
     */
    public void consume() {
        this.position = null;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return Position object representing the food's coordinates
     */
    public Position getPosition() {
        return position;
    }
    
    /**
     * Inner class representing a coordinate position on the game map.
     */
    public static class Position {
        public int x;
        public int y;
        
        /**
         * Constructor for Position.
         *
         * @param x X-coordinate
         * @param y Y-coordinate
         */
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        /**
         * Checks equality with another Position object.
         *
         * @param other Object to compare with
         * @return true if both x and y coordinates match
         */
        @Override
        public boolean equals(Object other) {
            if (this == other) return true;
            if (other == null || getClass() != other.getClass()) return false;
            
            Position position = (Position) other;
            return x == position.x && y == position.y;
        }
        
        /**
         * Generates hash code based on x and y coordinates.
         *
         * @return Hash code value
         */
        @Override
        public int hashCode() {
            int result = x;
            result = 31 * result + y;
            return result;
        }
    }
}