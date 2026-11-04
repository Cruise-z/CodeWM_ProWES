#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <cstdint>

// Enum to represent game state
enum class GameState : std::int8_t {
    RUNNING = 0,
    GAME_OVER = 1
};

class Rules {
public:
    // Constructor
    Rules();
    
    // Destructor
    ~Rules() = default;
    
    // Deleted copy constructor and assignment operator
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;
    
    // Check if snake collides with walls or itself
    bool CheckCollision(const Snake& snake, const Map& map) const;
    
    // Check if snake consumes food
    bool CheckFoodConsumption(const Snake& snake, const Food& food) const;
    
    // Update game state based on current conditions
    GameState UpdateGameState(const Snake& snake, const Food& food, const Map& map) const;

private:
    // Helper function to check if two points are equal
    bool PointsEqual(const Point& p1, const Point& p2) const;
};

#endif // RULES_H