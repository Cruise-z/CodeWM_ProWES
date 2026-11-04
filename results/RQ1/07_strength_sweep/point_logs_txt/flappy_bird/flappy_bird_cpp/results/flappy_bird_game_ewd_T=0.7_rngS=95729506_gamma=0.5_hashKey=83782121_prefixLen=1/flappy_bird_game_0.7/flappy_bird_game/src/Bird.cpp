#include "Bird.h"

// Constructor initializes bird properties
Bird::Bird() : position_(0.0f), velocity_(0.0f) {}

// Flap method increases the bird's velocity (upward motion)
void Bird::flap() {
    velocity_ = -5.0f;  // Positive velocity means upward movement
}

// Fall method applies gravity to the bird
void Bird::fall() {
    velocity_ += 0.5f;  // Gravity effect
    position_ += velocity_;  // Update position based on velocity
}

// Get the current position of the bird
float Bird::getPosition() const {
    return position_;
}

// Get the current velocity of the bird
float Bird::getVelocity() const {
    return velocity_;
}