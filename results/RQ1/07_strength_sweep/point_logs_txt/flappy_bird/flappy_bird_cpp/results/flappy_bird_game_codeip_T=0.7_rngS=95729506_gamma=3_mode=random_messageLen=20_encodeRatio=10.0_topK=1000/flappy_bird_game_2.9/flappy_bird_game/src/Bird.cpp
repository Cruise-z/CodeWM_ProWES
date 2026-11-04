#include "Bird.h"

Bird::Bird() : velocity_(0.0), position_(300.0) {}

Bird::~Bird() = default;

void Bird::flap() {
    // When bird flaps, it goes up with a fixed velocity
    velocity_ = -8.0;
}

void Bird::fall() {
    // Apply gravity to the bird's velocity
    velocity_ += 0.5;
    
    // Update position based on velocity
    position_ += velocity_;
}

double Bird::getVelocity() const {
    return velocity_;
}

double Bird::getPosition() const {
    return position_;
}