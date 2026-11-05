#include "Bird.h"
#include <cmath>

Bird::Bird() 
    : position_(200.0f), 
      velocity_(0.0f) {}

void Bird::flap() {
    // Apply upward force when flapping
    velocity_ = -8.0f;
}

void Bird::fall() {
    // Apply gravity
    velocity_ += 0.5f;
    position_ += velocity_;
}

float Bird::getPosition() const {
    return position_;
}

float Bird::getVelocity() const {
    return velocity_;
}