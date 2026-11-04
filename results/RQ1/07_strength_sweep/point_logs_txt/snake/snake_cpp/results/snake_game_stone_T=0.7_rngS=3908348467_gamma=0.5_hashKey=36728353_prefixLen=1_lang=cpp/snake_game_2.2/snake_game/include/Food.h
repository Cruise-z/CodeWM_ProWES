#ifndef FOOD_H
#define FOOD_H

#include <utility>

/**
 * @brief Represents the food item in the game.
 * 
 * The Food class manages the food's position and provides functionality
 * for generating new food items and consuming them.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance with default settings.
     * 
     * Initializes the food with a default position.
     */
    Food();

    /**
     * @brief Generates a new food item at a random position.
     * 
     * Places the food at a random location within the game map boundaries.
     * 
     * @param map_width The width of the game map
     * @param map_height The height of the game map
     */
    void generate(int map_width, int map_height);

    /**
     * @brief Consumes the food item.
     * 
     * Marks the food as consumed, typically used when the snake eats it.
     * After consumption, the food should be regenerated.
     */
    void consume();

    /**
     * @brief Sets the food's position.
     * 
     * Updates the position of the food item.
     * 
     * @param position A pair representing the new position (x, y)
     */
    void setPosition(const std::pair<int, int>& position);

    /**
     * @brief Gets the current position of the food.
     * 
     * @return A pair representing the position (x, y)
     */
    std::pair<int, int> getPosition() const;

    /**
     * @brief Checks if the food is currently consumed.
     * 
     * @return True if the food has been consumed, false otherwise
     */
    bool isConsumed() const;

private:
    /** @brief The position of the food item */
    std::pair<int, int> position_;
    
    /** @brief Flag indicating whether the food has been consumed */
    bool consumed_;
};

#endif // FOOD_H