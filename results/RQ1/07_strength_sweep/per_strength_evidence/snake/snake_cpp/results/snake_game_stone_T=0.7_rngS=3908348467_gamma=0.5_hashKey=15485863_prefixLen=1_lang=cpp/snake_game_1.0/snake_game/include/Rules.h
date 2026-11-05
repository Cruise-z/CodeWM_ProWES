#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <utility>

class Rules {
public:
    Rules();
    ~Rules() = default;
    
    // Check if snake has collided with walls or itself
    bool checkCollision(const Snake& snake, const Map& map) const;
    
    // Check if snake has consumed food
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;
    
    // Update game state based on current conditions
    void updateGameState(Snake& snake, Food& food, const Map& map);
    
    // Check if game is over (collision occurred)
    bool isGameOver(const Snake& snake, const Map& map) const;
    
    // Check if game is won (optional win condition)
    bool isGameWon(const Snake& snake) const;
};

#endif // RULES_H