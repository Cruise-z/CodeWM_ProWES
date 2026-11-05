#include "Bird.h"

// Constructor implementation
Bird::Bird() 
    : position_(0.0f), 
      velocity_(0.0f) {}

// Flap method implementation
void Bird::flap() {
    // Apply an upward force by increasing velocity
    velocity_ = -5.0f;  // Adjust this value to control flap strength
}

// Fall method implementation
void Bird::fall() {
    // Apply gravity by increasing velocity downward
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