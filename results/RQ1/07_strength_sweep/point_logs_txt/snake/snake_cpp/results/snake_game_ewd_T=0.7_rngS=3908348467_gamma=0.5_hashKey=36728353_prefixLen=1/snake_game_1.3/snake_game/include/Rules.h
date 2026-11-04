#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <utility>

class Rules {
public:
    // Constructor
    Rules();
    
    // Deleted copy constructor and assignment operator
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;
    
    // Check if the snake has collided with itself or the boundaries
    bool checkCollision(const Snake& snake, const Map& map) const;
    
    // Check if the snake has eaten the food
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;
    
    // Update game state based on current conditions
    void updateGameState(Snake& snake, Food& food, const Map& map);

private:
    // Helper method to check if two positions are equal
    bool positionsEqual(std::pair<int, int> pos1, std::pair<int, int> pos2) const;
};

#endif // RULES_H