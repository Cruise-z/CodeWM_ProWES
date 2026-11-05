#include "Bird.h"

Bird::Bird() : position_(0.0f), velocity_(0.0f) {}

void Bird::flap() {
    // Apply upward force when flapping
    velocity_ = -5.0f;  // Adjust this value to control flap strength
}

void Bird::fall() {
    // Apply gravity
    velocity_ += 0.5f;  // Adjust this value to control gravity strength
    position_ += velocity_;  // Update position based on velocity
}

float Bird::getPosition() const {
    return position_;
}

float Bird::getVelocity() const {
    return velocity_;
}