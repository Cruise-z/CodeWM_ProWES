#ifndef FOOD_H
#define FOOD_H

#include "Map.h"

class Food {
public:
    // Constructor initializes the food at a given position
    explicit Food(const Position& position);

    // Generate new food at a random position within the map boundaries
    void generate(const Map& map);

    // Consume the food (typically called when snake eats it)
    void consume();

    // Get the current position of the food
    Position getPosition() const;

    // Check if food is currently active (not consumed)
    bool isActive() const;

private:
    // Position of the food
    Position position_;
    
    // Flag indicating whether food is active (visible/available)
    bool active_;
};

#endif // FOOD_H