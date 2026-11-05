#include "Bird.h"

// Constructor implementation
Bird::Bird() : position_(300.0) {}

// Destructor implementation
Bird::~Bird() = default;

// Flap method implementation - makes the bird jump upward
void Bird::flap() {
    position_ += kFlapStrength_;
}

// Fall method implementation - applies gravity to make bird fall
void Bird::fall() {
    position_ += kGravity_;
}

// Get position method implementation
double Bird::getPosition() const {
    return position_;
}