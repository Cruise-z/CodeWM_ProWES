#ifndef FOOD_H
#define FOOD_H

#include <cstdint>
#include "Snake.h"  // Required for Position struct

class Food {
public:
    // Constructor initializes food to a default invalid position
    Food();
    
    // Destructor
    ~Food() = default;
    
    // Deleted copy constructor and assignment operator
    Food(const Food&) = delete;
    Food& operator=(const Food&) = delete;
    
    // Generate food at a random position within the given bounds
    void generate(std::int32_t map_width, std::int32_t map_height);
    
    // Consume the food (typically called when snake eats it)
    void consume();
    
    // Get the current position of the food
    const Position& getPosition() const;
    
    // Check if food is currently active/visible
    bool isActive() const;
    
    // Reset the food to inactive state
    void reset();

private:
    // Position of the food
    Position position_;
    
    // Flag indicating whether food is currently active
    bool active_;
};

#endif // FOOD_H