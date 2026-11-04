#include "Bird.h"

Bird::Bird()
    : velocity_(0.0),
      position_(300.0) {}  // Default y position

Bird::~Bird() = default;

void Bird::flap() {
    // Apply upward velocity when flapping
    velocity_ = -8.0;  // Adjust this value to control jump height
}

void Bird::fall() {
    // Apply gravity to decrease velocity over time
    velocity_ += 0.5;  // Adjust this value to control gravity strength
    
    // Update position based on velocity
    position_ += velocity_;
}

double Bird::getVelocity() const {
    return velocity_;
}

double Bird::getPosition() const {
    return position_;
}