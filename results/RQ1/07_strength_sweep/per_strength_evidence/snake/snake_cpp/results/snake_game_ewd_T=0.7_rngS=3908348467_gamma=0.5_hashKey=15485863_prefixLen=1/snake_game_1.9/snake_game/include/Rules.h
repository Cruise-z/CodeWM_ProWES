#ifndef RULES_H
#define RULES_H

#include <cstdint>
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Game rules and state transition manager
 * 
 * This class implements the core game rules including collision detection,
 * food consumption logic, and game state updates. It handles the logical
 * flow of the game and ensures proper state transitions between game events.
 */
class Rules {
public:
    /**
     * @brief Construct a new Rules object
     */
    Rules();

    /**
     * @brief Check for collisions between snake and game boundaries/walls
     * 
     * Determines if the snake has collided with the game map boundaries
     * or with itself.
     * 
     * @param snake Current snake object
     * @param map Game map for boundary checking
     * @return true if collision occurred, false otherwise
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Check if snake has consumed food
     * 
     * Determines if the snake's head is currently at the same position
     * as the food.
     * 
     * @param snake Current snake object
     * @param food Current food object
     * @return true if food was consumed, false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Update game state based on current conditions
     * 
     * This method orchestrates the necessary state updates including:
     * - Checking for collisions
     * - Checking for food consumption
     * - Growing the snake if food was consumed
     * - Regenerating food if needed
     * 
     * @param snake Reference to the snake object to update
     * @param food Reference to the food object to update
     * @param map Reference to the game map for boundary checking
     */
    void updateGameState(Snake& snake, Food& food, const Map& map);

private:
    /// Flag to track if game is currently running
    bool is_running_;
};

#endif // RULES_H