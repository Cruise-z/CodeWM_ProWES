#include "Bird.h"

Bird::Bird()
    : x_(0.0f), y_(0.0f), velocity_(0.0f) {}

Bird::~Bird() = default;

void Bird::flap() {
    // Flap increases the bird's upward velocity
    velocity_ = -5.0f;
    y_ += velocity_;
}

void Bird::fall() {
    // Apply gravity by increasing velocity
    velocity_ += 0.5f;
    y_ += velocity_;
}

float Bird::getPositionX() const {
    return x_;
}

float Bird::getPositionY() const {
    return y_;
}