#include "Bird.h"

// Constructor implementation
Bird::Bird() : position_(200.0f), velocity_(0.0f) {}

// Flap method implementation
void Bird::flap() {
    // Apply upward force to bird
    velocity_ = -8.0f;
}

// Fall method implementation
void Bird::fall() {
    // Apply gravity to bird
    velocity_ += 0.5f;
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