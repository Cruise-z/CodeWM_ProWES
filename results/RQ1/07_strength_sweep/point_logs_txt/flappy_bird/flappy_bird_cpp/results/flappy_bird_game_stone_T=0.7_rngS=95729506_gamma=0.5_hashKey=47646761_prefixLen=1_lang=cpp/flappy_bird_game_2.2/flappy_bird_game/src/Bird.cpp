#include "Bird.h"

// Constructor implementation
Bird::Bird() : position_(0) {}

// Flap method implementation
void Bird::flap() {
    // In a real implementation, this would make the bird jump upward
    // For this simplified version, we'll just increment the position
    position_ += 1;
}

// Fall method implementation
void Bird::fall() {
    // In a real implementation, this would make the bird fall due to gravity
    // For this simplified version, we'll just increment the position
    position_ += 1;
}

// Get position method implementation
int Bird::get_position() const {
    return position_;
}