#ifndef FOOD_H
#define FOOD_H

/**
 * @brief Represents a food item in the game
 * 
 * The Food class handles the generation and consumption of food items
 * that the snake can eat to grow longer. It manages the food's position
 * and provides methods for generating new food and consuming existing food.
 */
class Food {
public:
    /**
     * @brief Construct a new Food object
     */
    Food();

    /**
     * @brief Destroy the Food object
     */
    ~Food();

    /**
     * @brief Generate a new food item at a random position
     * 
     * This method generates a new food item at a random valid position
     * on the game map. The position is guaranteed to be valid and not
     * occupied by the snake.
     * 
     * @return Position where the food was generated
     */
    Position generate();

    /**
     * @brief Consume the current food item
     * 
     * This method attempts to consume the currently existing food item.
     * If food exists, it is consumed and the method returns true.
     * If no food exists, the method returns false.
     * 
     * @return True if food was consumed, false otherwise
     */
    bool consume();

    /**
     * @brief Check if food currently exists
     * 
     * @return True if food exists, false otherwise
     */
    bool exists() const;

    /**
     * @brief Get the current position of the food
     * 
     * @return Position of the food, or invalid position if no food exists
     */
    Position get_position() const;

private:
    // Food properties
    Position position_;  // Current position of the food
    bool exists_;        // Flag indicating whether food currently exists
};

#endif // FOOD_H