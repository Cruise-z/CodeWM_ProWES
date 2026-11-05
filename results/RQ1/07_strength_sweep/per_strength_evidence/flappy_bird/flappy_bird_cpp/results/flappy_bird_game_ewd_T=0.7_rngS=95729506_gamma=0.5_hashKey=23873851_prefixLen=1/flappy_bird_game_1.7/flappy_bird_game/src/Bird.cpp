#include "Bird.h"

// Constructor implementation
Bird::Bird() : position_(300.0f), velocity_(0.0f) {}

// Destructor implementation
Bird::~Bird() = default;

// Flap method implementation
void Bird::flap() {
    // Apply upward force to the bird
    velocity_ = -8.0f;
}

// Fall method implementation
void Bird::fall() {
    // Apply gravity to the bird
    velocity_ += 0.5f;
    position_ += velocity_;
}

// Get position method implementation
float Bird::getPosition() const {
    return position_;
}