#include "Bird.h"

Bird::Bird() : position_(300.0f), velocity_(0.0f) {}

Bird::~Bird() = default;

void Bird::flap() {
    // Increase velocity upward when flapping
    velocity_ = -8.0f;
}

void Bird::fall() {
    // Apply gravity by increasing downward velocity
    velocity_ += 0.5f;
    position_ += velocity_;
}

float Bird::getPosition() const {
    return position_;
}