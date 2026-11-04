#include "Bird.h"

// Constructor initializes the bird with default position and velocity
Bird::Bird() : position_(250.0), velocity_(0.0) {}

// Destructor
Bird::~Bird() = default;

// Flap method applies an upward force to the bird
void Bird::flap() {
    velocity_ = kFlapStrength_;
}

// Fall method applies gravity to the bird's velocity
void Bird::fall() {
    velocity_ += kGravity_;
    position_ += velocity_;
}

// getPosition returns the current Y position of the bird
double Bird::getPosition() const {
    return position_;
}