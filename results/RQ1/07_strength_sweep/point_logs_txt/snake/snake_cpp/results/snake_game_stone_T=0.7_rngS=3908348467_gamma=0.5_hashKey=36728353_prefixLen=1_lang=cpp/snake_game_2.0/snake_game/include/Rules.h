#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"

class Rules {
public:
    // Constructor
    Rules();
    
    // Destructor
    ~Rules() = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;
    
    // Check if snake collides with walls or itself
    bool checkCollision(const Snake& snake, const Map& map) const;
    
    // Check if snake consumes food
    bool checkFoodConsumption(const Snake& snake, const Position& food_position) const;
    
    // Update game state based on current conditions
    void updateGameState(Snake& snake, Food& food, const Map& map);

private:
    // Helper method to check if snake collides with itself
    bool checkSelfCollision(const Snake& snake) const;
};

#endif // RULES_H