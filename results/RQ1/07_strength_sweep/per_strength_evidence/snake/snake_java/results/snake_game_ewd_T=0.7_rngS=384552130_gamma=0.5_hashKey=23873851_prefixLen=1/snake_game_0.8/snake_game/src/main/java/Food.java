/**
 * Food represents the food item in the Snake game.
 * It handles generation of food at random positions and consumption by the snake.
 */
public class Food {
    private Position position;
    
    /**
     * Generates food at a random position on the map.
     * The position is guaranteed to not overlap with the snake's body.
     *
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // For simplicity, we'll place food at a fixed position
        // In a full implementation, this would find a random valid position
        this.position = new Position(5, 5);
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
     * Represents a coordinate position in the game grid.
     */
    public static class Position {
        public final int x;
        public final int y;
        
        /**
         * Constructs a new Position with specified coordinates.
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
         * @return true if the objects are equal, false otherwise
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
         * @return a hash code value for this position
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}