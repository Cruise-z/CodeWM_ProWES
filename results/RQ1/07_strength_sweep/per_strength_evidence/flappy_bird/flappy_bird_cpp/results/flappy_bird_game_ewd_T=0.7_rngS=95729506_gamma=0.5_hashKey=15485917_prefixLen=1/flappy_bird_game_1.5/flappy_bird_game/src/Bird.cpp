#include "Bird.h"
#include <cmath>

// Constructor implementation
Bird::Bird() 
    : position_(250.0f),  // Default starting position
      velocity_(0.0f) {}   // Default zero velocity

// Flap method implementation - applies upward force
void Bird::flap() {
    velocity_ = -8.0f;  // Upward velocity when flapping
}

// Fall method implementation - applies gravity
void Bird::fall() {
    velocity_ += 0.5f;  // Gravity effect
    position_ += velocity_;  // Update position based on velocity
}

// Get position getter
float Bird::getPosition() const {
    return position_;
}

// Get velocity getter
float Bird::getVelocity() const {
    return velocity_;
}