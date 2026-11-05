#include "Bird.h"

Bird::Bird()
    : x_(100.0f),
      y_(300.0f),
      velocity_(0.0f) {}

void Bird::flap() {
    // When bird flaps, it goes upward with a fixed velocity
    velocity_ = -8.0f;
}

void Bird::fall() {
    // Apply gravity to the bird's velocity
    velocity_ += 0.5f;
    
    // Update bird's Y position based on velocity
    y_ += velocity_;
}

float Bird::getX() const {
    return x_;
}

float Bird::getY() const {
    return y_;
}

float Bird::getVelocity() const {
    return velocity_;
}