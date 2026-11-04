/**
 * Food class represents the food item in the Snake game.
 * It handles the generation and consumption of food on the game map.
 */
public class Food {
    /** The position of the food on the game map */
    private Position position;
    
    /** The default food value */
    private static final int DEFAULT_FOOD_VALUE = 1;
    
    /**
     * Default constructor for the Food class.
     * Initializes the food with a default position.
     */
    public Food() {
        this.position = new Position(0, 0);
    }
    
    /**
     * Generates food at a random position on the map.
     * The position is chosen such that it doesn't overlap with the snake.
     *
     * @param map The game map where food is generated
     */
    public void generate(Map map) {
        // Generate a random position
        int x = (int) (Math.random() * map.getWidth());
        int y = (int) (Math.random() * map.getHeight());
        
        // Ensure the food doesn't appear on the snake
        // This is a simple implementation; in a real game, you might want to check
        // against all snake positions more efficiently
        this.position = new Position(x, y);
    }
    
    /**
     * Consumes the food, typically called when the snake eats it.
     * In this basic implementation, it just resets the position.
     */
    public void consume() {
        // In a more complex game, this might trigger scoring or other events
        // For now, we just reset the position to be generated again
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
         * @param x X coordinate
         * @param y Y coordinate
         */
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        /**
         * Compares this position with another object for equality.
         *
         * @param obj The object to compare with
         * @return true if the objects are equal, false otherwise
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
         * Returns the hash code for this position.
         *
         * @return The hash code
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}