#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <utility>

/**
 * @brief Game rules and state management class
 * 
 * This class encapsulates all the game rules including collision detection,
 * food consumption checks, and game state updates.
 */
class Rules {
public:
    /**
     * @brief Construct a new Rules object
     */
    Rules();

    /**
     * @brief Check if the snake has collided with anything
     * 
     * This includes checking for self-collision (snake hitting itself)
     * and wall collision (snake moving outside map boundaries).
     * 
     * @param snake The snake entity to check
     * @param map The game map for boundary checking
     * @return true if collision occurred
     * @return false otherwise
     */
    bool CheckCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Check if the snake has consumed food
     * 
     * Determines if the snake's head is at the same position as the food.
     * 
     * @param snake The snake entity to check
     * @param food The food entity to check against
     * @return true if food is consumed
     * @return false otherwise
     */
    bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Update the game state based on current conditions
     * 
     * This method handles state transitions such as:
     * - Growing the snake when food is consumed
     * - Ending the game when collision occurs
     * 
     * @param snake Reference to the snake to potentially grow
     * @param food Reference to the food to potentially consume
     * @param game_over Reference to boolean flag indicating game status
     * @return true if game should continue
     * @return false if game should end
     */
    bool UpdateGameState(Snake& snake, Food& food, bool& game_over) const;

private:
    // No private members required for this implementation
};

#endif // RULES_H