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
    
    // Check if the snake has collided with the boundaries or itself
    bool checkCollision(const Snake& snake, const Map& map) const;
    
    // Check if the snake has consumed the food
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;
    
    // Update game state based on current conditions
    void updateGameState(Snake& snake, Food& food, const Map& map);

private:
    // Helper function to check if snake collides with itself
    bool checkSelfCollision(const Snake& snake) const;
};

#endif // RULES_H