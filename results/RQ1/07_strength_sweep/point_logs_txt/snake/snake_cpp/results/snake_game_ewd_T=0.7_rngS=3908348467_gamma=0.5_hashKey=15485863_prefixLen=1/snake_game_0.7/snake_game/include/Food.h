#ifndef FOOD_H
#define FOOD_H

#include <utility>

/**
 * @brief Represents the food entity in the game.
 * 
 * The Food class manages the food's position and provides functionality
 * for generating new food at random locations and consuming existing food.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food object.
     * 
     * Initializes the food at a default position.
     */
    Food();

    /**
     * @brief Generates new food at a random location on the map.
     * 
     * Places the food at a position that does not collide with the snake's body.
     * 
     * @param snake_head_position The current position of the snake's head.
     * @param snake_body_positions The positions of all snake body segments.
     * @param map_width The width of the game map.
     * @param map_height The height of the game map.
     */
    void generate(const std::pair<int, int>& snake_head_position,
                  const std::vector<std::pair<int, int>>& snake_body_positions,
                  int map_width,
                  int map_height);

    /**
     * @brief Consumes the current food.
     * 
     * Marks the food as consumed, typically used when the snake eats it.
     */
    void consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * @return std::pair<int, int> The x and y coordinates of the food.
     */
    std::pair<int, int> getPosition() const;

    /**
     * @brief Checks if the food has been consumed.
     * 
     * @return bool True if the food has been consumed, false otherwise.
     */
    bool isConsumed() const;

private:
    std::pair<int, int> position_; ///< Current position of the food
    bool consumed_; ///< Flag indicating whether the food has been consumed
};

#endif // FOOD_H