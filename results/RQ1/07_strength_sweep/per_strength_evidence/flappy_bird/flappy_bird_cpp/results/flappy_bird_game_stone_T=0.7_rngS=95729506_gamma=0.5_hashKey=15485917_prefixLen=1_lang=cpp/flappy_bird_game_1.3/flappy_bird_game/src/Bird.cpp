#include "Bird.h"

Bird::Bird() : position_(0.0f), velocity_(0.0f) {}

void Bird::flap() {
    // When bird flaps, it gains upward velocity
    velocity_ = -5.0f;  // Negative velocity means upward movement
}

void Bird::fall() {
    // Apply gravity - increase downward velocity
    velocity_ += 0.5f;
    // Update position based on velocity
    position_ += velocity_;
}

float Bird::getPosition() const {
    return position_;
}

float Bird::getVelocity() const {
    return velocity_;
}