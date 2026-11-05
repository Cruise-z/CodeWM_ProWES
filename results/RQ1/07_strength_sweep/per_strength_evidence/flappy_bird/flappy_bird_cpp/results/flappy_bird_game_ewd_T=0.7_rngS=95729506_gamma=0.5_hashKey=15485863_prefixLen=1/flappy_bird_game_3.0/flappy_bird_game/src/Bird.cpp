#include "Bird.h"

// Constructor implementation
Bird::Bird() : position_(0) {}

// Destructor implementation
Bird::~Bird() = default;

// Flap method implementation
void Bird::flap() {
    position_ += kLift;
}

// Fall method implementation
void Bird::fall() {
    position_ += kGravity;
}

// GetPosition method implementation
int Bird::GetPosition() const {
    return position_;
}