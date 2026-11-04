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
    
    // Deleted copy constructor and assignment operator to prevent copying
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;
    
    // Check if the snake has collided with itself or the boundaries
    bool checkCollision(const Snake& snake, const Map& map) const;
    
    // Check if the snake has consumed food
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;
    
    // Update game state based on current conditions
    void updateGameState(Snake& snake, Food& food, const Map& map);

private:
    // Helper method to check if snake's head collides with any part of its body
    bool checkSelfCollision(const Snake& snake) const;
    
    // Helper method to check if snake's head is out of map boundaries
    bool checkBoundaryCollision(const Snake& snake, const Map& map) const;
};

#endif // RULES_H