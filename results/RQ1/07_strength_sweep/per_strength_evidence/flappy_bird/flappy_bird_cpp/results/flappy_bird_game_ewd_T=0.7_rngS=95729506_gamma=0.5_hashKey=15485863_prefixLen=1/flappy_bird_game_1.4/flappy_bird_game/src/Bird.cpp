#include "Bird.h"

Bird::Bird() : position_(300.0f), velocity_(0.0f) {}

Bird::~Bird() = default;

void Bird::flap() {
    // Apply upward force to the bird
    velocity_ = -8.0f;
}

void Bird::fall() {
    // Apply gravity to the bird
    velocity_ += 0.5f;
    position_ += velocity_;
}

float Bird::getPosition() const {
    return position_;
}