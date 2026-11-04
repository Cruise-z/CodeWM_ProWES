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
    
    // Deleted copy constructor and assignment operator to prevent copying
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;
    
    // Check if the snake collides with the boundaries of the map
    bool checkBoundaryCollision(const Snake& snake, const Map& map) const;
    
    // Check if the snake collides with itself
    bool checkSelfCollision(const Snake& snake) const;
    
    // Check if the snake has eaten the food
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;
    
    // Update the game state based on current conditions
    void updateGameState(Snake& snake, Food& food, const Map& map);

private:
    // Helper function to check if two points are at the same position
    bool isAtSamePosition(const Point& p1, const Point& p2) const;
};

#endif // RULES_H