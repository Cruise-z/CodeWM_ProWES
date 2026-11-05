#ifndef RULES_H
#define RULES_H

#include <cstdint>
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Game rules and state transition manager
 * 
 * This class encapsulates all the game rules including collision detection,
 * food consumption logic, and game state updates. It provides methods to
 * evaluate game conditions and update the game state accordingly.
 */
class Rules {
public:
    /**
     * @brief Construct a new Rules object
     * 
     * Initializes the rules manager with default settings.
     */
    Rules();

    /**
     * @brief Check for collisions between snake and map boundaries
     * 
     * Determines if the snake has collided with the game map boundaries.
     * 
     * @param snake The snake object to check
     * @param map The game map to check against
     * @return true if collision occurred with map boundaries
     * @return false otherwise
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Check if snake has consumed food
     * 
     * Determines if the snake's head is at the same position as the food.
     * 
     * @param snake The snake object to check
     * @param food The food object to check against
     * @return true if snake has consumed food
     * @return false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Update game state based on current conditions
     * 
     * Applies all necessary state updates including snake movement,
     * food consumption, and potential game over conditions.
     * 
     * @param snake The snake object to update
     * @param food The food object to update
     * @param map The game map to check against
     */
    void updateGameState(Snake& snake, Food& food, const Map& map);

private:
    /// Flag to track if game is over
    bool game_over_;
};

#endif // RULES_H