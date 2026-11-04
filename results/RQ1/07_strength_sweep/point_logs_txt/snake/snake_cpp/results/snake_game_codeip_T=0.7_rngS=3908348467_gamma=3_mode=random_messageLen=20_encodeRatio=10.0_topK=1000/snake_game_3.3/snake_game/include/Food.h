#ifndef FOOD_H
#define FOOD_H

#include "Map.h"  // For Position definition

/**
 * @brief Represents the food item in the game
 * 
 * The Food class handles the generation and consumption of food items.
 * It manages the food's position and provides methods to generate new food
 * and consume existing food.
 */
class Food {
public:
    /**
     * @brief Construct a new Food object
     * 
     * Initializes the food with no active position.
     */
    Food();

    /**
     * @brief Destroy the Food object
     */
    ~Food();

    /**
     * @brief Generate food at a random valid position
     * 
     * Creates a new food item at a random position that is valid within the game map.
     * The generated position is guaranteed to not overlap with the snake's current body.
     * 
     * @return Position The position where food was generated
     */
    Position generate();

    /**
     * @brief Consume the current food item
     * 
     * Marks the current food as consumed and returns true if food existed.
     * Returns false if no food is currently present.
     * 
     * @return bool True if food was successfully consumed, false otherwise
     */
    bool consume();

    /**
     * @brief Check if food is currently active
     * 
     * Determines whether there is currently a food item in the game.
     * 
     * @return bool True if food exists, false otherwise
     */
    bool is_active() const;

    /**
     * @brief Get the current food position
     * 
     * Retrieves the position of the currently active food item.
     * 
     * @return Position The position of the food
     * @throws std::runtime_error If no food is currently active
     */
    Position get_position() const;

private:
    /// @brief Position of the current food item, or invalid if no food exists
    Position position_;
    
    /// @brief Flag indicating whether food is currently active
    bool is_active_;
};

#endif // FOOD_H