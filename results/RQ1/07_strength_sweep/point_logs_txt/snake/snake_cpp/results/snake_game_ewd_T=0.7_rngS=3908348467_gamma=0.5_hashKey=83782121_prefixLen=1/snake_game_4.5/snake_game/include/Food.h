#ifndef FOOD_H
#define FOOD_H

#include <vector>
#include "Map.h"

/**
 * @brief Represents the food entity in the game.
 * 
 * The Food class handles the generation, consumption, and positioning of food items
 * that the snake can eat to grow in length.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * Initializes the food with a default position.
     */
    Food();

    /**
     * @brief Generates new food at a random valid position on the map.
     * 
     * The generated position will not overlap with any existing snake segments.
     * 
     * @param map Reference to the game map to ensure valid placement.
     * @param snake Reference to the snake to avoid placing food on top of it.
     */
    void generate(const Map& map, const Snake& snake);

    /**
     * @brief Handles the consumption of food by the snake.
     * 
     * Marks the food as consumed, typically triggering regeneration of new food.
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
     * @return True if the food has been eaten; false otherwise.
     */
    bool is_consumed() const;

private:
    std::vector<int> position_; ///< Position of the food item on the map
    bool consumed_;             ///< Flag indicating whether the food has been consumed
};

#endif // FOOD_H