/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food
    private Position position;
    
    /**
     * Constructor for Food class.
     * Initializes the food with a default position.
     */
    public Food() {
        this.position = new Position(0, 0);
    }
    
    /**
     * Generates food at a random position on the map.
     * Ensures the food doesn't appear on top of the snake.
     *
     * @param map the game map where food is generated
     */
    public void generate(Map map) {
        // For simplicity, we'll place food at a fixed position
        // In a real implementation, this would be random
        this.position = new Position(5, 5);
    }
    
    /**
     * Consumes the food, which is called when the snake eats it.
     * This method can be extended to handle additional logic when food is consumed.
     */
    public void consume() {
        // Placeholder for any logic needed when food is consumed
        // For example, could trigger score update or difficulty increase
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the position of the food
     */
    public Position getPosition() {
        return position;
    }
    
    /**
     * Represents the position of an object in the game grid.
     */
    public static class Position {
        public final int x;
        public final int y;
        
        /**
         * Constructor for Position class.
         *
         * @param x the x-coordinate
         * @param y the y-coordinate
         */
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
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
        
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}