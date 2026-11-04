#include "Bird.h"
#include <cmath>

// Constructor implementation
Bird::Bird() : position_(300.0f), velocity_(0.0f) {}

// Flap method implementation - applies upward force to the bird
void Bird::flap() {
    // Apply an upward impulse to the bird's velocity
    velocity_ = -8.0f;  // Adjust this value to control flap strength
}

// Fall method implementation - applies gravity to the bird
void Bird::fall() {
    // Apply gravity to the bird's velocity
    velocity_ += 0.5f;  // Adjust this value to control gravity strength
    
    // Update the bird's position based on its velocity
    position_ += velocity_;
}

// Get the current position of the bird
float Bird::getPosition() const {
    return position_;
}

// Get the current velocity of the bird
float Bird::getVelocity() const {
    return velocity_;
}