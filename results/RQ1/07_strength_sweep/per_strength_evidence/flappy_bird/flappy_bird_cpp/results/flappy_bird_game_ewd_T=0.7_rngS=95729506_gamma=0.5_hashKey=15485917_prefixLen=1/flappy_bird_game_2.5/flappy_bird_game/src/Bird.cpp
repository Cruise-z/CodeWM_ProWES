#include "Bird.h"

// Constructor implementation
Bird::Bird() : position_(250.0), velocity_(0.0) {}

// Flap method implementation - increases velocity upward
void Bird::flap() {
    velocity_ = -8.0;  // Upward velocity
}

// Fall method implementation - applies gravity
void Bird::fall() {
    velocity_ += 0.5;  // Gravity effect
    position_ += velocity_;  // Update position based on velocity
}

// Getter for position
double Bird::getPosition() const {
    return position_;
}

// Getter for velocity
double Bird::getVelocity() const {
    return velocity_;
}