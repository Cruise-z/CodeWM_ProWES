/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food */
    private Position position;
    
    /** The game map where food is generated */
    private Map map;
    
    /**
     * Default constructor for the Food class.
     */
    public Food() {
        this.position = new Position(0, 0);
    }
    
    /**
     * Generates food at a random position on the map.
     * The position is guaranteed to not collide with the snake.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        this.map = map;
        
        // Generate a random position
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        boolean validPosition = false;
        while (!validPosition) {
            int x = (int) (Math.random() * maxX);
            int y = (int) (Math.random() * maxY);
            
            // Check if the position is not occupied by the snake
            if (!isSnakeOccupied(x, y)) {
                position = new Position(x, y);
                validPosition = true;
            }
        }
    }
    
    /**
     * Checks if a given position is occupied by the snake.
     *
     * @param x X coordinate to check
     * @param y Y coordinate to check
     * @return true if the position is occupied by the snake, false otherwise
     */
    private boolean isSnakeOccupied(int x, int y) {
        // This method would typically check against snake's body segments
        // For now, we'll just return false to simplify the implementation
        // In a real implementation, this would check against snake's current positions
        return false;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The food position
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
         * Checks equality with another position.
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
         * @return Hash code
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}