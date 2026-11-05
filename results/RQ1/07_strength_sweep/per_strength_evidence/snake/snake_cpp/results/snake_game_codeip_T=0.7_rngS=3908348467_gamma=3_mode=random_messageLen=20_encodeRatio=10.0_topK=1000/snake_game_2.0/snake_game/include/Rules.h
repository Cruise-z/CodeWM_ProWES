#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"

class Rules {
public:
    // Check if the snake collides with the boundaries of the map
    bool checkBoundaryCollision(const Snake& snake, const Map& map) const;
    
    // Check if the snake collides with itself
    bool checkSelfCollision(const Snake& snake) const;
    
    // Check if the snake has consumed the food
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;
    
    // Update the game state based on current conditions
    void updateGameState(Snake& snake, Food& food, const Map& map);

private:
    // Helper function to determine if two positions are equal
    bool positionsEqual(const Position& pos1, const Position& pos2) const;
};

#endif // RULES_H