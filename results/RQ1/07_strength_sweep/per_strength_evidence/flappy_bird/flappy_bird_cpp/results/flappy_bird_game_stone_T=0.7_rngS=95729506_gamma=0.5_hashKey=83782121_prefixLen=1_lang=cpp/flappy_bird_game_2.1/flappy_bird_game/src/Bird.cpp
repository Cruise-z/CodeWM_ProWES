#include "Bird.h"

// Constructor implementation
Bird::Bird() 
    : position_(250.0),  // Starting Y position
      velocity_(0.0) {   // Initial velocity
}

// Destructor implementation
Bird::~Bird() = default;

// Flap method implementation - applies upward force to bird
void Bird::flap() {
    velocity_ = kLift_;  // Reset velocity to lift value
}

// Fall method implementation - applies gravity to bird
void Bird::fall() {
    velocity_ += kGravity_;  // Apply gravity
    position_ += velocity_;  // Update position based on velocity
}

// getPosition method implementation - returns current Y position
double Bird::getPosition() const {
    return position_;
}