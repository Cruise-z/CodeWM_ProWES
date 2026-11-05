#include "Bird.h"

Bird::Bird() : position_(200.0f), velocity_(0.0f) {}

void Bird::flap() {
    // When bird flaps, it goes up by reducing velocity
    velocity_ = -8.0f;
}

void Bird::fall() {
    // Apply gravity - increase velocity to make bird fall
    velocity_ += 0.5f;
    // Update position based on velocity
    position_ += velocity_;
}

float Bird::getPosition() const {
    return position_;
}