#include "Bird.h"

Bird::Bird() : position_y_(300.0f), velocity_(0.0f) {}

void Bird::flap() {
    // Apply upward velocity when flapping
    velocity_ = -8.0f;
}

void Bird::fall() {
    // Apply gravity to the bird
    velocity_ += 0.5f;
    position_y_ += velocity_;
}

float Bird::getPosition() const {
    return position_y_;
}