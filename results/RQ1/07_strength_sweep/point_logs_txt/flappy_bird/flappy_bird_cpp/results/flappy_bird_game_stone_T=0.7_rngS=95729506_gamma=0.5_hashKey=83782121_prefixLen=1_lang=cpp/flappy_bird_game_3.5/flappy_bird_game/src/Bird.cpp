#include "Bird.h"

// Constructor implementation
Bird::Bird() : position_(0) {}

// Destructor implementation
Bird::~Bird() = default;

// Flap method implementation
void Bird::flap() {
    position_ += kFlapStrength_;
}

// Fall method implementation
void Bird::fall() {
    position_ += kGravity_;
}

// Get position method implementation
int Bird::getPosition() const {
    return position_;
}