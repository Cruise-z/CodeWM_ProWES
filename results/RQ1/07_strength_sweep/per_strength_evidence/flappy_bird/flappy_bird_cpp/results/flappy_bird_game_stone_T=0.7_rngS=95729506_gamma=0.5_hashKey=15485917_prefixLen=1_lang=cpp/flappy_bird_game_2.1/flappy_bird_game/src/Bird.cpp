#include "Bird.h"

// Constructor implementation
Bird::Bird() : position_(0.0f), velocity_(0.0f) {}

// Flap method implementation
void Bird::flap() {
    // When bird flaps, it gains upward velocity
    velocity_ = -5.0f;  // Negative velocity means upward movement
}

// Fall method implementation
void Bird::fall() {
    // Apply gravity effect - increase downward velocity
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