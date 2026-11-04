#include "Bird.h"

// Constructor implementation
Bird::Bird() 
    : position_y_(300.0f),  // Default starting position
      velocity_(0.0f) {}     // Default initial velocity

// Flap method implementation
void Bird::flap() {
    // Apply upward force when flapping
    velocity_ = -8.0f;  // Set velocity to negative to move bird up
}

// Fall method implementation
void Bird::fall() {
    // Apply gravity effect
    velocity_ += 0.5f;  // Increase velocity downward
    position_y_ += velocity_;  // Update position based on velocity
}

// Get position getter
float Bird::getPosition() const {
    return position_y_;
}