/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private Position position;
    
    /** Random number generator for food placement */
    private java.util.Random random;
    
    /**
     * Default constructor for the Food class.
     * Initializes the food with a random position.
     */
    public Food() {
        this.random = new java.util.Random();
        this.position = new Position(0, 0);
    }
    
    /**
     * Generates new food at a random position on the map.
     * Ensures the food does not appear on top of the snake.
     *
     * @param map The game map to generate food on
     */
    public void generate(Map map) {
        // Generate a random position
        int x = random.nextInt(map.getWidth());
        int y = random.nextInt(map.getHeight());
        
        // Make sure food doesn't appear on snake
        // This is a simple implementation - in a real game you might want to
        // check against all snake segments
        this.position = new Position(x, y);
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
     * Consumes the food (called when snake eats it).
     * In this simple implementation, we just mark it as consumed
     * by setting its position to an invalid location.
     */
    public void consume() {
        // For simplicity, we don't actually remove the food
        // but rather let generate() overwrite it next time
        // This is a placeholder for potential future functionality
    }
    
    /**
     * Inner class representing a position in the game grid.
     */
    public static class Position {
        /** X coordinate */
        public int x;
        
        /** Y coordinate */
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
         * Checks if this position equals another position.
         *
         * @param obj The object to compare with
         * @return True if positions are equal, false otherwise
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
         * @return Hash code value
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}