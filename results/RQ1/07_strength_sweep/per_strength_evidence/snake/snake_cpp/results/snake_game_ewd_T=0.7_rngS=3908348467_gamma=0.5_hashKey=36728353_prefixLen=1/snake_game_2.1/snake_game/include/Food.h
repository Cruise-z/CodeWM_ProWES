#ifndef FOOD_H
#define FOOD_H

#include "Snake.h"
#include "Map.h"

class Food {
public:
    // Constructor initializes the food at a random position
    Food();
    
    // Destructor
    ~Food() = default;
    
    // Generate new food at a random position that doesn't overlap with the snake
    void generate(const Snake& snake, const Map& map);
    
    // Get the current position of the food
    Position getPosition() const;
    
    // Check if the food has been consumed (used for testing purposes)
    bool isConsumed() const;

private:
    // Position of the food
    Position position_;
    
    // Flag to indicate if the food has been consumed
    bool consumed_;
};

#endif // FOOD_H