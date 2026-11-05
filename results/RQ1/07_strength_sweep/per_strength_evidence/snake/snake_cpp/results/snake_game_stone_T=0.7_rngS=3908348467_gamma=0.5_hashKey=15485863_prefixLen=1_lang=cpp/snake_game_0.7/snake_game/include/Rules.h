#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <vector>

/// @brief Rules entity managing game logic and state transitions
/// This class implements the core game rules including collision detection,
/// food consumption logic, and game state management
class Rules {
public:
    /// @brief Construct a new Rules object
    Rules();

    /// @brief Check if the snake collides with the map boundaries
    /// @param snake Snake entity to check
    /// @param map Game map to check against
    /// @return true if collision with boundaries occurs, false otherwise
    bool checkBoundaryCollision(const Snake& snake, const Map& map) const;

    /// @brief Check if the snake collides with itself
    /// @param snake Snake entity to check
    /// @return true if self-collision occurs, false otherwise
    bool checkSelfCollision(const Snake& snake) const;

    /// @brief Check if the snake has consumed food
    /// @param snake Snake entity to check
    /// @param food Food entity to check against
    /// @return true if snake head is at the same position as food, false otherwise
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /// @brief Update game state based on current conditions
    /// @param snake Snake entity to update
    /// @param food Food entity to update
    /// @param map Game map for boundary checking
    /// @return true if game should continue, false if game over
    bool updateGameState(Snake& snake, Food& food, const Map& map);

private:
    /// @brief Maximum number of moves allowed before game ends (for safety)
    static const int kMaxMoves_;
};

#endif // RULES_H