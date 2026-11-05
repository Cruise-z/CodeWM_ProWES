#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"

class Rules {
public:
    Rules() = default;
    ~Rules() = default;
    
    // Check if the snake has collided with itself or the boundaries
    bool checkCollision(const Snake& snake, const Map& map) const;
    
    // Check if the snake has consumed the food
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;
    
    // Update the game state based on current conditions
    void updateGameState(Snake& snake, Food& food, const Map& map);

private:
    // Helper function to check if snake collides with itself
    bool checkSelfCollision(const Snake& snake) const;
    
    // Helper function to check if snake collides with map boundaries
    bool checkBoundaryCollision(const Snake& snake, const Map& map) const;
};

#endif // RULES_H