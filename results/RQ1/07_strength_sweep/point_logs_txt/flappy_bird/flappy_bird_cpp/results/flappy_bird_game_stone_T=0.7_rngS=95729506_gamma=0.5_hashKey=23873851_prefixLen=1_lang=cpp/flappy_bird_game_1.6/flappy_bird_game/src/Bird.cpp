#include "Bird.h"

// Constructor implementation
Bird::Bird() : position_(300.0) {}

// Destructor implementation
Bird::~Bird() = default;

// Flap method implementation
void Bird::flap() {
    position_ += kLift_;
}

// Fall method implementation
void Bird::fall() {
    position_ += kGravity_;
}

// Get position method implementation
double Bird::getPosition() const {
    return position_;
}