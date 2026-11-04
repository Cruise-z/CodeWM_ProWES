#include "Bird.h"

Bird::Bird() : position_(200.0f), velocity_(0.0f) {}

void Bird::flap() {
    // When bird flaps, it gets an upward velocity
    velocity_ = -8.0f;
}

void Bird::fall() {
    // Apply gravity to the bird's velocity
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