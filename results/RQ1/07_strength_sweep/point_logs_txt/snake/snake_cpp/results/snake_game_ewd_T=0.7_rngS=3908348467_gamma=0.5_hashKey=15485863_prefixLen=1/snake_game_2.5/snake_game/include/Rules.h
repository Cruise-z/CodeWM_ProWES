#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <cstdint>

class Rules {
public:
    // Constructor
    Rules();
    
    // Destructor
    ~Rules() = default;
    
    // Deleted copy constructor and assignment operator
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;
    
    // Check if snake collides with itself or boundaries
    bool checkCollision(const Snake& snake, const Map& map) const;
    
    // Check if snake has consumed food
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;
    
    // Update game state based on current conditions
    void updateGameState(Snake& snake, Food& food, const Map& map);

private:
    // Helper method to check if snake head is at food position
    bool isSnakeAtFood(const Snake& snake, const Food& food) const;
    
    // Helper method to check if snake collides with itself
    bool checkSelfCollision(const Snake& snake) const;
    
    // Helper method to check if snake is out of bounds
    bool checkBoundaryCollision(const Snake& snake, const Map& map) const;
};

#endif // RULES_H