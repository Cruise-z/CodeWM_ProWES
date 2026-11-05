#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"

// Enum to represent the game state
enum class GameState : uint8_t {
    PLAYING,
    GAME_OVER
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
    
    // Check if the snake collides with itself or the boundaries
    bool checkCollision(const Snake& snake, const Map& map) const;
    
    // Check if the snake has consumed the food
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;
    
    // Update the game state based on current conditions
    GameState updateGameState(const Snake& snake, const Food& food, const Map& map) const;

private:
    // Helper method to check if a point is within the map boundaries
    bool isWithinBoundaries(const Point& point, const Map& map) const;
};

#endif // RULES_H