#ifndef FOOD_H
#define FOOD_H

#include <vector>
#include "Map.h"

/**
 * @brief Represents the food entity in the game.
 * 
 * The Food class handles the generation, positioning, and consumption of food items.
 * It ensures that food appears at valid locations on the game map and can be consumed
 * by the snake to increase its length.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * Initializes the food at a random valid position on the game map.
     */
    Food();

    /**
     * @brief Generates new food at a random valid position.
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
     * After consumption, a new food item should be generated.
     */
    void consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * @return A vector containing the x and y coordinates of the food item.
     */
    std::vector<int> get_position() const;

    /**
     * @brief Checks if the food has been consumed.
     * 
     * @return True if the food has been consumed, false otherwise.
     */
    bool is_consumed() const;

private:
    std::vector<int> position_;  ///< Position of the food item on the map
    bool consumed_;              ///< Flag indicating whether the food has been consumed
};

#endif // FOOD_H