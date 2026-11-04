#include "Bird.h"

// Constructor implementation
Bird::Bird() : position_(0) {}

// Flap method implementation
void Bird::flap() {
    // In a real implementation, this would make the bird jump upward
    // For this simple test version, we'll just leave the position unchanged
    // or could implement a simple upward movement if needed
}

// Fall method implementation
void Bird::fall() {
    // Bird falls down by incrementing its position
    position_++;
}

// Get position method implementation
int Bird::get_position() const {
    return position_;
}