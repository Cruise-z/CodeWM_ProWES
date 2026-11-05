#include "Bird.h"

Bird::Bird() : position_y_(300.0f), velocity_y_(0.0f) {}

void Bird::flap() {
    // Apply upward force when bird flaps
    velocity_y_ = -8.0f;
}

void Bird::fall() {
    // Apply gravity to make bird fall
    velocity_y_ += 0.5f;
    position_y_ += velocity_y_;
}

float Bird::getPosition() const {
    return position_y_;
}

float Bird::getVelocity() const {
    return velocity_y_;
}