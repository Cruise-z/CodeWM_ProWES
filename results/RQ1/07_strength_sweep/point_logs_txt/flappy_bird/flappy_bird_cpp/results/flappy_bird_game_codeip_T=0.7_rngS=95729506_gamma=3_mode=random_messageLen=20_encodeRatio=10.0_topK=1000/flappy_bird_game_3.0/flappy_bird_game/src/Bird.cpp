#include "Bird.h"

Bird::Bird() : position_(0.0), velocity_(0.0) {}

void Bird::flap() {
    // When the bird flaps, it gains upward velocity
    velocity_ = -5.0;  // Set a fixed upward velocity
}

void Bird::fall() {
    // Apply gravity to the bird's velocity
    velocity_ += 0.5;  // Gravity constant
    
    // Update position based on velocity
    position_ += velocity_;
}

double Bird::getPosition() const {
    return position_;
}