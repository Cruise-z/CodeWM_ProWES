#ifndef FOOD_H
#define FOOD_H

#include <vector>
#include "Map.h"

/**
 * @brief Represents the food entity in the game.
 * 
 * The Food class handles the generation, positioning, and consumption of food items.
 * It provides methods to manage food placement and interaction with the snake.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * Initializes the food at a default position.
     */
    Food();

    /**
     * @brief Generates new food at a random valid position on the map.
     * 
     * Places the food at a location that does not overlap with the snake's body.
     * 
     * @param map Reference to the game map to ensure valid placement.
     * @param snake Reference to the snake to avoid placing food on top of it.
     */
    void generate(const Map& map, const Snake& snake);

    /**
     * @brief Consumes the current food item.
     * 
     * Marks the food as consumed, typically triggering the snake to grow.
     * After consumption, the food should be regenerated.
     */
    void consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * @return A vector containing the x and y coordinates of the food item.
     */
    std::vector<int> get_position() const;

    /**
     * @brief Checks if food is currently available (not consumed).
     * 
     * @return True if the food exists and hasn't been consumed; false otherwise.
     */
    bool is_available() const;

private:
    std::vector<int> position_; ///< Position of the food item on the map
    bool available_;            ///< Flag indicating whether food is currently on the map
};

#endif // FOOD_H