#include "Bird.h"

Bird::Bird() : position_(0.0f), velocity_(0.0f) {}

void Bird::flap() {
    // When bird flaps, it gains upward velocity
    velocity_ = -5.0f;  // Adjust this value to control flap strength
}

void Bird::fall() {
    // Apply gravity to the bird's velocity
    velocity_ += 0.5f;  // Adjust this value to control gravity strength
    
    // Update position based on velocity
    position_ += velocity_;
}

float Bird::getPosition() const {
    return position_;
}

float Bird::getVelocity() const {
    return velocity_;
}