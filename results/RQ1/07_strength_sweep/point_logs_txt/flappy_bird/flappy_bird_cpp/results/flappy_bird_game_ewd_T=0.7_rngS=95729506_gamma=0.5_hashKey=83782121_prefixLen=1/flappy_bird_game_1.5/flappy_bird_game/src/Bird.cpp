#include "Bird.h"

Bird::Bird() : position_y_(300.0f), velocity_y_(0.0f) {}

void Bird::flap() {
    // When bird flaps, it gains upward velocity
    velocity_y_ = -8.0f;
}

void Bird::fall() {
    // Apply gravity to the bird's velocity
    velocity_y_ += 0.5f;
    
    // Update position based on velocity
    position_y_ += velocity_y_;
}

float Bird::getPosition() const {
    return position_y_;
}

float Bird::getVelocity() const {
    return velocity_y_;
}