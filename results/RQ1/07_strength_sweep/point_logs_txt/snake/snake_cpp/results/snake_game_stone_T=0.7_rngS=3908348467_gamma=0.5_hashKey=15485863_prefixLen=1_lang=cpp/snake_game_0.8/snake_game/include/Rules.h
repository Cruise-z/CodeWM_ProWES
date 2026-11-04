#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <vector>

/// @brief Rules entity managing game logic and state transitions
/// This class implements the core game rules including collision detection,
/// food consumption, and game state management
class Rules {
public:
    /// @brief Construct a new Rules object
    Rules();

    /// @brief Check if the snake collides with boundaries or itself
    /// @param snake Snake entity to check for collisions
    /// @param map Map entity representing game boundaries
    /// @return true if collision occurs, false otherwise
    bool checkCollision(const Snake& snake, const Map& map) const;

    /// @brief Check if the snake has consumed food
    /// @param snake Snake entity to check
    /// @param food Food entity to check
    /// @return true if food was consumed, false otherwise
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /// @brief Update game state based on current conditions
    /// @param snake Snake entity to update
    /// @param food Food entity to update
    /// @param map Map entity for boundary checks
    /// @return true if game should continue, false if game over
    bool updateGameState(Snake& snake, Food& food, const Map& map);

private:
    /// @brief Flag indicating if the game is currently running
    bool is_running_;
};

#endif // RULES_H