/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption mechanics.
 */
public class Food {
    /** The current position of the food item */
    private Position position;
    
    /** Default constructor for the Food class */
    public Food() {
        this.position = new Position(0, 0);
    }
    
    /**
     * Generates food at a random position on the map.
     * Ensures the food doesn't appear on top of the snake.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        // Generate a random position
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Keep generating until we find a position not occupied by snake
        boolean validPosition = false;
        while (!validPosition) {
            int x = (int) (Math.random() * maxX);
            int y = (int) (Math.random() * maxY);
            
            // Check if this position is not occupied by snake
            if (!map.isOccupied(x, y)) {
                this.position = new Position(x, y);
                validPosition = true;
            }
        }
    }
    
    /**
     * Consumes the food item.
     * This method is called when the snake eats the food.
     * In this implementation, it just resets the position to invalid state.
     * The actual generation happens in the generate() method.
     */
    public void consume() {
        // Food is consumed by moving it off-screen or setting to invalid position
        this.position = new Position(-1, -1);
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
     * Inner class representing a position in the game grid.
     */
    public static class Position {
        /** X coordinate */
        public int x;
        
        /** Y coordinate */
        public int y;
        
        /**
         * Constructs a new Position with given coordinates.
         *
         * @param x The x coordinate
         * @param y The y coordinate
         */
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        /**
         * Checks if this position equals another position.
         *
         * @param obj The other position to compare with
         * @return true if positions are equal, false otherwise
         */
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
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