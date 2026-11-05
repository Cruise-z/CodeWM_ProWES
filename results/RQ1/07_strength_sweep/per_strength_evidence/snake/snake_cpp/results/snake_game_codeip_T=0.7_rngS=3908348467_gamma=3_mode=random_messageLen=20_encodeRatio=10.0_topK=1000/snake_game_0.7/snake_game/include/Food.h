#ifndef FOOD_H
#define FOOD_H

#include "Map.h"
#include <optional>

class Food {
public:
    // Constructor
    Food();
    
    // Destructor
    ~Food() = default;
    
    // Deleted copy constructor and assignment operator to prevent copying
    Food(const Food&) = delete;
    Food& operator=(const Food&) = delete;
    
    // Generate food at a specific position
    void generate(const Position& position);
    
    // Consume the food (remove it from the game)
    void consume();
    
    // Check if food currently exists
    bool exists() const;
    
    // Get the current position of the food
    std::optional<Position> getPosition() const;

private:
    // Optional position of the food (nullopt if food is consumed)
    std::optional<Position> position_;
};

#endif // FOOD_H