/**
 * Food class represents the food entity in the game.
 * It handles food generation at random positions and consumption logic.
 */
public class Food {
    /** The current position of the food */
    private Position position;
    
    /** Default constructor for the Food class */
    public Food() {
        this.position = new Position(0, 0);
    }
    
    /**
     * Generates food at a random position on the map.
     * The position is chosen to avoid overlapping with the snake's body.
     *
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // Generate a random position until it doesn't collide with snake
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            
            // Check if this position is valid (not occupied by snake)
            validPosition = !map.isOccupied(x, y);
            
            // If position is valid, set it as food position
            if (validPosition) {
                this.position = new Position(x, y);
            }
        }
    }
    
    /**
     * Consumes the food, which is called when snake eats it.
     * In this simple implementation, we just mark the food as consumed
     * by resetting its position to an invalid location.
     */
    public void consume() {
        // Reset position to indicate food has been consumed
        this.position = new Position(-1, -1);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the food position
     */
    public Position getPosition() {
        return position;
    }
}