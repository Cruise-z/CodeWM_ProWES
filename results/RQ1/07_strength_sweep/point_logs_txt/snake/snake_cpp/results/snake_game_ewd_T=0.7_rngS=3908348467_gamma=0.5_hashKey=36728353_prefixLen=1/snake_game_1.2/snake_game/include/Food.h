#ifndef FOOD_H
#define FOOD_H

#include "Map.h"
#include <utility>

class Food {
public:
    // Constructor
    Food();
    
    // Deleted copy constructor and assignment operator
    Food(const Food&) = delete;
    Food& operator=(const Food&) = delete;
    
    // Generate food at a random position on the map
    void generate(const Map& map);
    
    // Consume the food (typically called when snake eats it)
    void consume();
    
    // Get the current position of the food
    std::pair<int, int> getPosition() const;
    
    // Check if food is currently available
    bool isAvailable() const;

private:
    // Position of the food
    std::pair<int, int> position_;
    
    // Flag indicating if food is currently available
    bool available_;
};

#endif // FOOD_H