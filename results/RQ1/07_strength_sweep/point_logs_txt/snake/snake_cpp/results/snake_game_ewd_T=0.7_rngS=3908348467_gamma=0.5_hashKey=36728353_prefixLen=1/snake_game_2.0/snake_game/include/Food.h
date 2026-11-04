#ifndef FOOD_H
#define FOOD_H

#include "Snake.h"
#include "Map.h"

class Food {
public:
    // Constructor initializes food at a random position
    Food();
    
    // Destructor
    ~Food() = default;
    
    // Generate new food position avoiding snake body
    void generate(const Snake& snake, const Map& map);
    
    // Get current food position
    Point getPosition() const;
    
    // Check if food has been consumed (optional helper for game logic)
    bool isConsumed() const;

private:
    // Current position of the food
    Point position_;
    
    // Flag indicating whether food has been consumed
    bool consumed_;
};

#endif // FOOD_H