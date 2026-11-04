#ifndef FOOD_H
#define FOOD_H

#include <utility>

// Type alias for food position
using Position = std::pair<int, int>;

// Food class represents the food entity in the game
class Food {
public:
    // Constructor initializes the food at a random position
    Food();
    
    // Generate new food at a random valid position
    void generate();
    
    // Consume the food (this would typically trigger regeneration)
    void consume();
    
    // Get the current position of the food
    Position get_position() const;
    
    // Check if food is currently active (not consumed)
    bool is_active() const;

private:
    // Position of the food
    Position position_;
    
    // Flag indicating if food is currently active
    bool is_active_;
};

#endif // FOOD_H