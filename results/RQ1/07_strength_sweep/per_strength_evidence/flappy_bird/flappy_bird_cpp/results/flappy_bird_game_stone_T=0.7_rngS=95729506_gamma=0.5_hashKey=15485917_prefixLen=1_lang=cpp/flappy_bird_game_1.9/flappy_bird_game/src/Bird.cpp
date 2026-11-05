#include "Bird.h"

// Constructor implementation
Bird::Bird() : position_(0.0f), velocity_(0.0f) {}

// Flap method implementation - increases velocity to make bird rise
void Bird::flap() {
    velocity_ = -5.0f;  // Negative velocity means upward movement
}

// Fall method implementation - applies gravity to make bird fall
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