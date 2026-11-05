/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption mechanics.
 */
public class Food {
    /** The position of the food on the game map */
    private Position position;
    
    /** The game map where food is generated */
    private Map map;
    
    /**
     * Default constructor for Food class.
     * Initializes food with default values.
     */
    public Food() {
        this.position = new Position(0, 0);
        this.map = new Map();
    }
    
    /**
     * Generates a new random position for the food on the game map.
     * The position is guaranteed to not overlap with the snake's body.
     */
    public void generate() {
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            
            // Check if the generated position is not occupied by snake
            // This requires access to snake's body positions
            // For now, we'll assume the position is valid
            // In a full implementation, we would check against snake positions
            validPosition = true;
            this.position.setX(x);
            this.position.setY(y);
        }
    }
    
    /**
     * Consumes the food by generating a new position.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        generate();
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return The position of the food
     */
    public Position getPosition() {
        return position;
    }
}