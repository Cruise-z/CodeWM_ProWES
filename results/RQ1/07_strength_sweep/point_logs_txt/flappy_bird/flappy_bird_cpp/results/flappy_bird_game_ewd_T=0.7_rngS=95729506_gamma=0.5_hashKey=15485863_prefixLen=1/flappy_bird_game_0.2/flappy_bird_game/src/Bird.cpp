#include "Bird.h"

// Constructor implementation
Bird::Bird() : position_y_(300.0f), velocity_(0.0f) {}

// Flap method implementation
void Bird::flap() {
    // Apply upward velocity when flapping
    velocity_ = -8.0f;
}

// Fall method implementation
void Bird::fall() {
    // Apply gravity to the bird's velocity
    velocity_ += 0.5f;
    
    // Update position based on velocity
    position_y_ += velocity_;
}

// Get position method implementation
float Bird::getPosition() const {
    return position_y_;
}