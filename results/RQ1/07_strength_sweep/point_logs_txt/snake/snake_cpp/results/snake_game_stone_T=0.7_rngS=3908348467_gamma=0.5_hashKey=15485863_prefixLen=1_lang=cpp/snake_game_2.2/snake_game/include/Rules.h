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
    
    // Check if snake collides with itself or boundaries
    bool CheckCollision(const Snake& snake, const Map& map) const;
    
    // Check if snake has consumed food
    bool CheckFoodConsumption(const Snake& snake, const Food& food) const;
    
    // Update game state based on current conditions
    void UpdateGameState(Snake& snake, Food& food, const Map& map) const;

private:
    // Helper function to check if snake collides with its own body
    bool CheckSelfCollision(const Snake& snake) const;
    
    // Helper function to check if snake collides with map boundaries
    bool CheckBoundaryCollision(const Snake& snake, const Map& map) const;
};

#endif // RULES_H