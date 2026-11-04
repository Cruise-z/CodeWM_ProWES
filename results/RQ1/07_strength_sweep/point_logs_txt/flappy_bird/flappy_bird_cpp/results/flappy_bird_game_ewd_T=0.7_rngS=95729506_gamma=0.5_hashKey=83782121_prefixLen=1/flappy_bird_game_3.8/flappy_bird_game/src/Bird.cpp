#include "Bird.h"
#include <cmath>

Bird::Bird() : velocity_(0.0), position_(300.0) {}

Bird::~Bird() = default;

void Bird::flap() {
    // Apply upward force when bird flaps
    velocity_ = -8.0;  // Positive velocity means moving upward
}

void Bird::fall() {
    // Apply gravity to bird
    velocity_ += 0.5;  // Gravity acceleration
    position_ += velocity_;  // Update position based on velocity
}

double Bird::getVelocity() const {
    return velocity_;
}

double Bird::getPosition() const {
    return position_;
}