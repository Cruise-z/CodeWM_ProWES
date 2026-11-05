#ifndef FOOD_H
#define FOOD_H

#include "Map.h"
#include "Snake.h"
#include <random>

class Food {
public:
    // Constructor
    Food();
    
    // Destructor
    ~Food() = default;
    
    // Deleted copy constructor and assignment operator
    Food(const Food&) = delete;
    Food& operator=(const Food&) = delete;
    
    // Generate food at a random position on the map
    Point generate(const Map& map);
    
    // Check if food is at the specified position
    bool isAtPosition(const Point& position) const;
    
    // Get the current food position
    Point getPosition() const;

private:
    // Current food position
    Point position_;
    
    // Random number generator for food placement
    std::mt19937 rng_;
};

#endif // FOOD_H