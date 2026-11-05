#include "Bird.h"

// Constructor implementation
Bird::Bird() : position_(0) {}

// Destructor implementation
Bird::~Bird() = default;

// Flap method implementation
void Bird::flap() {
    position_ += kFlapStrength;
}

// Fall method implementation
void Bird::fall() {
    position_ += kGravity;
}

// Get position method implementation
int Bird::getPosition() const {
    return position_;
}