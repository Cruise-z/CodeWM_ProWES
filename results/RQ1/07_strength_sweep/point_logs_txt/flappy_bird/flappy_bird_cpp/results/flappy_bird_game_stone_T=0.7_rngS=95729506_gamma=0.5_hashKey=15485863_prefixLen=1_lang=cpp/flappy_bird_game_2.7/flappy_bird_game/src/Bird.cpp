#include "Bird.h"

// Constructor implementation
Bird::Bird() : position_(300.0f), velocity_(0.0f) {}

// Flap method implementation
void Bird::flap() {
    // Apply upward force by decreasing velocity
    velocity_ = -8.0f;
}

// Fall method implementation
void Bird::fall() {
    // Apply gravity by increasing velocity
    velocity_ += 0.5f;
    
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