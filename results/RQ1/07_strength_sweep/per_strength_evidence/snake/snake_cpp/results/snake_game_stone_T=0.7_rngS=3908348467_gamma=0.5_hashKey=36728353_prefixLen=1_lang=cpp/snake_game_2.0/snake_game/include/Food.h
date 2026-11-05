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
    
    // Delete copy constructor and assignment operator to prevent copying
    Food(const Food&) = delete;
    Food& operator=(const Food&) = delete;
    
    // Generate food at a random position on the map
    Position generate(const Map& map);
    
    // Check if food is at a given position
    bool isAtPosition(const Position& pos) const;
    
    // Get food position
    Position getPosition() const;

private:
    Position position_;
    std::mt19937 rng_;  // Random number generator
};

#endif // FOOD_H