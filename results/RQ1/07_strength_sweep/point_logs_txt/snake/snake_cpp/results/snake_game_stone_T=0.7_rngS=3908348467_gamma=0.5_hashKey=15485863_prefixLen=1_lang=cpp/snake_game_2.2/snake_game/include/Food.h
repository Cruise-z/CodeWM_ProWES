#ifndef FOOD_H
#define FOOD_H

#include "Map.h"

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
    void Generate();
    
    // Consume the food (reset its position)
    void Consume();
    
    // Get the current position of the food
    Position GetPosition() const;
    
    // Set the position of the food
    void SetPosition(const Position& pos);

private:
    Position position_;  // Current position of the food
    Map* map_;         // Pointer to the game map (for boundary checking)
};

#endif // FOOD_H