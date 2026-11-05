#include "Bird.h"

// Constructor implementation
Bird::Bird() : position_(0.0f), velocity_(0.0f) {}

// Flap method implementation
void Bird::flap() {
    // Apply an upward force to the bird
    velocity_ = -5.0f;  // Adjust this value to control flap strength
}

// Fall method implementation
void Bird::fall() {
    // Apply gravity to the bird
    velocity_ += 0.5f;  // Adjust this value to control gravity strength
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