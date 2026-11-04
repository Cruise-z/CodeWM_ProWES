#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"

/// @brief Contains game rules and state transition logic
class Rules {
public:
    /// @brief Construct a new Rules object
    Rules();

    /// @brief Check if the snake has collided with itself or the boundaries
    /// @param snake The snake to check
    /// @param map The game map
    /// @return True if collision occurred, false otherwise
    bool CheckCollision(const Snake& snake, const Map& map) const;

    /// @brief Check if the snake has consumed food
    /// @param snake The snake to check
    /// @param food The food to check
    /// @return True if food was consumed, false otherwise
    bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

    /// @brief Update the game state based on current conditions
    /// @param snake The snake entity
    /// @param food The food entity
    /// @param map The game map
    /// @return True if game should continue, false if game over
    bool UpdateGameState(Snake& snake, Food& food, const Map& map);

private:
    /// @brief Check if two positions are equal
    /// @param pos1 First position
    /// @param pos2 Second position
    /// @return True if positions are equal, false otherwise
    bool PositionsEqual(const std::pair<int, int>& pos1, const std::pair<int, int>& pos2) const;
};

#endif // RULES_H