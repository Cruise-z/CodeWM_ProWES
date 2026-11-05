#include "Bird.h"
#include <cmath>

Bird::Bird() 
    : position_(300.0f),  // Default starting position
      velocity_(0.0f) {}    // Default initial velocity

void Bird::flap() {
    // Apply upward force when flapping
    velocity_ = -8.0f;  // Positive velocity means going up
}

void Bird::fall() {
    // Apply gravity
    velocity_ += 0.5f;  // Gravity acceleration
    position_ += velocity_;  // Update position based on velocity
}

float Bird::getPosition() const {
    return position_;
}

float Bird::getVelocity() const {
    return velocity_;
}