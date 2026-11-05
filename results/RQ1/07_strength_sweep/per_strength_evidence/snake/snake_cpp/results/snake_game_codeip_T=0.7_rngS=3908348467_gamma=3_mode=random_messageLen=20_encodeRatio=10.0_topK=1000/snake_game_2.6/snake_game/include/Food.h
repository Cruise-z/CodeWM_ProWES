#ifndef FOOD_H
#define FOOD_H

#include "Snake.h"
#include <cstdlib>
#include <ctime>

// Structure to represent a position on the game grid
struct Position {
    int32_t x;
    int32_t y;
};

class Food {
public:
    // Constructor initializes food at a random position
    Food();
    
    // Destructor
    ~Food() = default;
    
    // Deleted copy constructor and assignment operator
    Food(const Food&) = delete;
    Food& operator=(const Food&) = delete;
    
    // Generate food at a random position
    Position generate();
    
    // Consume the food and return true if successful
    bool consume();
    
    // Get the current position of the food
    Position get_position() const;
    
    // Check if food is currently active (exists)
    bool is_active() const;

private:
    // Position of the food
    Position position_;
    
    // Flag indicating whether food is currently active
    bool active_;
};

#endif // FOOD_H