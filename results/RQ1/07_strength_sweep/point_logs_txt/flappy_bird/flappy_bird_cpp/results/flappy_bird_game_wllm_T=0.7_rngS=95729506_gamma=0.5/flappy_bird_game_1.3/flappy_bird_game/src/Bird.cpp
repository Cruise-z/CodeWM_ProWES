#include "Bird.h"
#include <cmath>

// Constructor implementation
Bird::Bird() 
    : position_(200.0f),  // Default position
      velocity_(0.0f) {}    // Default velocity

// Flap method implementation
void Bird::flap() {
    // Apply upward force by decreasing velocity
    velocity_ = -8.0f;  // Adjust this value to control flap strength
}

// Fall method implementation
void Bird::fall() {
    // Apply gravity by increasing velocity
    velocity_ += 0.5f;  // Adjust this value to control gravity strength
    
    // Update position based on velocity
    position_ += velocity_;
}

// Get position getter
float Bird::getPosition() const {
    return position_;
}

// Get velocity getter
float Bird::getVelocity() const {
    return velocity_;
}