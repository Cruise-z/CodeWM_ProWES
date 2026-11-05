#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <vector>

class Rules {
public:
    // Constructor
    Rules();
    
    // Deleted copy constructor and assignment operator
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;
    
    // Check if snake collides with boundaries or itself
    bool checkCollision(const Snake& snake, const Map& map) const;
    
    // Check if snake has consumed food
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;
    
    // Update game state based on current conditions
    void updateGameState(Snake& snake, Food& food, const Map& map);

private:
    // Helper function to check if snake collides with itself
    bool checkSelfCollision(const Snake& snake) const;
    
    // Helper function to check if snake collides with map boundaries
    bool checkBoundaryCollision(const Snake& snake, const Map& map) const;
};

#endif // RULES_H