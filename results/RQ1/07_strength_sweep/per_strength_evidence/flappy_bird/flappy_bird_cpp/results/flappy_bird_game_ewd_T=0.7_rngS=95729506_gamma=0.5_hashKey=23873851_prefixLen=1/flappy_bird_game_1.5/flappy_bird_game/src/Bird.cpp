#include "Bird.h"

// Constructor implementation
Bird::Bird() 
    : position_(200.0f),  // Default starting position
      velocity_(0.0f) {}    // Default initial velocity

// Flap method implementation - applies upward force to the bird
void Bird::flap() {
    velocity_ = -8.0f;  // Negative velocity means upward movement
}

// Fall method implementation - applies gravity to the bird
void Bird::fall() {
    velocity_ += 0.5f;  // Gravity acceleration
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