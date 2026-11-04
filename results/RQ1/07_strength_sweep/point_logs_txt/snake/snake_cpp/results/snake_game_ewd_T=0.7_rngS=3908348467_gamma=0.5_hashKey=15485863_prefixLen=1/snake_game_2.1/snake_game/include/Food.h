#ifndef FOOD_H
#define FOOD_H

#include "Map.h"
#include <random>

/**
 * @brief Food entity class
 * 
 * This class represents the food in the game, handling its generation
 * and consumption logic.
 */
class Food {
public:
    /**
     * @brief Construct a new Food object
     */
    Food();

    /**
     * @brief Get the current position of the food
     * @return Position of the food
     */
    Position getPosition() const;

    /**
     * @brief Set the position of the food
     * @param pos New position for the food
     */
    void setPosition(const Position& pos);

    /**
     * @brief Generate new food at a random position on the map
     * @param map Game map to generate food on
     */
    void generate(const Map& map);

    /**
     * @brief Consume the food (typically called when snake eats it)
     */
    void consume();

private:
    // Position of the food
    Position position_;
    
    // Flag indicating whether food is currently active/visible
    bool is_active_;
    
    // Random number generator for food placement
    std::mt19937 rng_;
};

#endif // FOOD_H