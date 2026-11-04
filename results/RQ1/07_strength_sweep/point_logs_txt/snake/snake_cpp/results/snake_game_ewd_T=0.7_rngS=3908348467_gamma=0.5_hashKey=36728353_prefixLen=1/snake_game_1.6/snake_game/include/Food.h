#ifndef FOOD_H
#define FOOD_H

#include <utility>

/**
 * @brief Represents the food entity in the game.
 * 
 * The Food class manages the generation and consumption of food items.
 * It provides functionality to generate food at random positions on the map
 * and to handle the consumption of food by the snake.
 */
class Food {
public:
    /**
     * @brief Construct a new Food object.
     * 
     * Initializes the food with a default position.
     */
    Food();

    /**
     * @brief Generate food at a random position within the map boundaries.
     * 
     * @param width The width of the game map.
     * @param height The height of the game map.
     */
    void generate(int width, int height);

    /**
     * @brief Consume the current food item.
     * 
     * Marks the food as consumed and prepares for generating new food.
     */
    void consume();

    /**
     * @brief Get the current position of the food.
     * 
     * @return std::pair<int, int> The x and y coordinates of the food.
     */
    std::pair<int, int> getPosition() const;

    /**
     * @brief Check if food is currently available.
     * 
     * @return true if food exists and has not been consumed.
     * @return false if food has been consumed.
     */
    bool isAvailable() const;

private:
    std::pair<int, int> position_;  ///< Current position of the food
    bool available_;                ///< Flag indicating if food is currently available
};

#endif // FOOD_H