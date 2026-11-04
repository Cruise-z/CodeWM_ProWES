#include "Bird.h"

// Constructor implementation
Bird::Bird() : position_(250.0f), velocity_(0.0f) {}

// Destructor implementation
Bird::~Bird() = default;

// Flap method implementation
void Bird::flap() {
    velocity_ = kFlapStrength_;
}

// Fall method implementation
void Bird::fall() {
    velocity_ += kGravity_;
    position_ += velocity_;
}

// Get position method implementation
float Bird::getPosition() const {
    return position_;
}