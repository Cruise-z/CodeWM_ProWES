#include "Bird.h"

// Constructor implementation
Bird::Bird() 
    : position_(0.0),
      velocity_(0.0) {
}

// Destructor implementation
Bird::~Bird() = default;

// Flap method implementation
void Bird::flap() {
    // Apply upward velocity when flapping
    velocity_ = -5.0;  // Adjust this value to control flap strength
}

// Fall method implementation
void Bird::fall() {
    // Apply gravity to the bird's velocity
    velocity_ += 0.5;  // Adjust this value to control gravity strength
    
    // Update position based on velocity
    position_ += velocity_;
}

// Get position method implementation
double Bird::getPosition() const {
    return position_;
}