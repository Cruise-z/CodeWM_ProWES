#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Manages game rules and state transitions
 * 
 * Implements all game logic rules including collision detection,
 * food consumption checks, and game state updates
 */
class Rules {
public:
    /**
     * @brief Construct a new Rules object
     * 
     * Initializes the rules manager with default settings
     */
    Rules();

    /**
     * @brief Check if the snake has collided with boundaries or itself
     * 
     * @param snake Reference to the snake entity
     * @param map Reference to the game map
     * @return true if collision occurred
     * @return false if no collision
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Check if the snake has consumed the food
     * 
     * @param snake Reference to the snake entity
     * @param food Reference to the food entity
     * @return true if food was consumed
     * @return false if food was not consumed
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Update the game state based on current conditions
     * 
     * This function should be called after each game tick to update
     * the overall game state
     * 
     * @param snake Reference to the snake entity
     * @param food Reference to the food entity
     * @param map Reference to the game map
     * @return true if game should continue
     * @return false if game should end
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map) const;

private:
    /** @brief Maximum number of moves before game over (optional enhancement) */
    static constexpr int MAX_MOVES = 1000;
    
    /** @brief Counter for game moves (optional enhancement) */
    int move_count_;
};

#endif // RULES_H