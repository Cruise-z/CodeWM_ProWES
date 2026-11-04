#include "Bird.h"

// Constructor implementation
Bird::Bird() : position_(200.0f), velocity_(0.0f) {}

// Destructor implementation
Bird::~Bird() = default;

// Flap method implementation
void Bird::flap() {
    // Apply an upward force by decreasing velocity
    velocity_ = -8.0f;
}

// Fall method implementation
void Bird::fall() {
    // Apply gravity by increasing velocity
    velocity_ += 0.5f;
    
    // Update position based on velocity
    position_ += velocity_;
}

// Get position method implementation
float Bird::getPosition() const {
    return position_;
}