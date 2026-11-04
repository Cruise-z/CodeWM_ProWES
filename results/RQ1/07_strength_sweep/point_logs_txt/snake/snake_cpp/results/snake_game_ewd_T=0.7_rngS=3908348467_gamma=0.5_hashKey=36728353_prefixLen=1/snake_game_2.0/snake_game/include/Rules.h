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
    
    // Check if snake has collided with walls or itself
    bool checkCollision(const Snake& snake, const Map& map) const;
    
    // Check if snake has consumed food
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;
    
    // Update game state after each move
    void updateGameState(Snake& snake, Food& food, const Map& map);

private:
    // Helper method to check if snake head collides with any body segment
    bool checkSelfCollision(const Snake& snake) const;
    
    // Helper method to check if snake head is out of map bounds
    bool checkBoundaryCollision(const Snake& snake, const Map& map) const;
};

#endif // RULES_H