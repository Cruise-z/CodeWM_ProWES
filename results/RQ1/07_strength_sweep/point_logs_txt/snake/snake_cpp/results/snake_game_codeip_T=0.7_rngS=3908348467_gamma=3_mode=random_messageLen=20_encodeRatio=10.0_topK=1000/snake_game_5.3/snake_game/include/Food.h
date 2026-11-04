#ifndef FOOD_H
#define FOOD_H

#include "Map.h"

// Structure to represent a position on the map
struct Position {
    int x;
    int y;
};

class Food {
public:
    // Constructor initializes the food
    explicit Food(const Map& map);
    
    // Generate food at a random valid position
    Position generate();
    
    // Consume the food and return whether it was successfully consumed
    bool consume();
    
    // Get current position of the food
    Position get_position() const;
    
    // Check if food is currently active (not consumed)
    bool is_active() const;

private:
    // Current position of the food
    Position position_;
    
    // Flag indicating if food is currently active
    bool is_active_;
    
    // Reference to the game map to ensure valid positions
    const Map& map_;
};

#endif // FOOD_H