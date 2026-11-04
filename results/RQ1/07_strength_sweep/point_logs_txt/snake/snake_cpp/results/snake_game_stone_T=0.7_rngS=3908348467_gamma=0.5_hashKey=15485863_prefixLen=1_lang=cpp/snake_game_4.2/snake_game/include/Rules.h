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
    
    // Check if the snake collides with the map boundaries
    bool checkCollision(const Snake& snake, const Map& map) const;
    
    // Check if the snake has consumed the food
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;
    
    // Update the game state based on current conditions
    void updateGameState(Snake& snake, Food& food, const Map& map);

private:
    // Helper function to check if two positions are equal
    bool positionsEqual(const Position& pos1, const Position& pos2) const;
};

#endif // RULES_H