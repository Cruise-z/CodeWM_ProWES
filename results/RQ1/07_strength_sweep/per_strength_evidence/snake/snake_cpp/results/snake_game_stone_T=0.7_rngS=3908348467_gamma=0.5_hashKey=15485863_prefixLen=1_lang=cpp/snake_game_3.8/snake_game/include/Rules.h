#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"

class Rules {
public:
    // Check if snake has collided with walls or itself
    bool checkCollision(const Snake& snake, const Map& map) const;
    
    // Check if snake has consumed food
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;
    
    // Update game state based on current conditions
    void updateGameState(Snake& snake, Food& food, Map& map, bool& game_over, int& score) const;

private:
    // Helper function to check if snake's head is at the same position as food
    bool isSnakeAtFoodPosition(const Snake& snake, const Food& food) const;
    
    // Helper function to check if snake collides with itself
    bool checkSelfCollision(const Snake& snake) const;
    
    // Helper function to check if snake hits the boundary
    bool checkBoundaryCollision(const Snake& snake, const Map& map) const;
};

#endif // RULES_H