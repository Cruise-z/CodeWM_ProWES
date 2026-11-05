#include "Bird.h"

// Constructor implementation
Bird::Bird() : position_(300.0), velocity_(0.0) {}

// Destructor implementation
Bird::~Bird() = default;

// Flap method implementation - increases upward velocity
void Bird::flap() {
    velocity_ = -10.0;  // Positive velocity means going up in game coordinates
}

// Fall method implementation - applies gravity to update position
void Bird::fall() {
    velocity_ += 0.5;  // Gravity acceleration
    position_ += velocity_;  // Update position based on velocity
}

// Get position method implementation
double Bird::getPosition() const {
    return position_;
}