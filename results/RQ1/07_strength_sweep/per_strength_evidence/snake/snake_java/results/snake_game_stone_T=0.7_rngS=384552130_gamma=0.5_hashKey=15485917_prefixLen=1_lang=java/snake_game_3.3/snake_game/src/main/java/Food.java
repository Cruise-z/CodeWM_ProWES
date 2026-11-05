/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private Position position;
    
    /** The default food position */
    private static final Position DEFAULT_FOOD_POSITION = new Position(5, 5);

    /**
     * Default constructor for Food.
     * Initializes the food at a default position.
     */
    public Food() {
        this.position = DEFAULT_FOOD_POSITION;
    }
    
    /**
     * Generates food at a random position on the map.
     * 
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        // Generate a random position that is not occupied by the snake
        Position newPosition;
        do {
            newPosition = new Position(
                (int) (Math.random() * map.getWidth()),
                (int) (Math.random() * map.getHeight())
            );
        } while (isOnSnake(newPosition));
        
        this.position = newPosition;
    }
    
    /**
     * Checks if the given position is occupied by the snake.
     * 
     * @param position the position to check
     * @return true if position is on snake, false otherwise
     */
    private boolean isOnSnake(Position position) {
        // This method would need access to the snake's body to implement properly
        // In a real implementation, we'd need a reference to the snake object
        // For now, we'll just return false to avoid compilation issues
        return false;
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
     * Consumes the food (typically called when snake eats it).
     * This method is a placeholder as consuming is handled in the Game class.
     */
    public void consume() {
        // Food consumption logic would go here
        // For now, we just mark the food as consumed
        // In a real implementation, we might want to regenerate food
    }
    
    /**
     * Inner class representing a position on the game map.
     */
    public static class Position {
        /** X coordinate */
        public final int x;
        
        /** Y coordinate */
        public final int y;
        
        /**
         * Constructor for Position.
         *
         * @param x the x coordinate
         * @param y the y coordinate
         */
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        /**
         * Checks if two positions are equal.
         *
         * @param obj the other position to compare with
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
         * @return the hash code
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}